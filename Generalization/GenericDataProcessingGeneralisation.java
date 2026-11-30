
package framework;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GenericDataProcessingGeneralisation {

    // ==========================================
    // PART 1: INTERFACE DEFINITIONS
    // ==========================================

    interface Validator<T> {
        boolean validate(T data);
    }

    interface Transformer<T, R> {
        R transform(T data);
    }

    interface DataSink<R> {
        void write(R data);

        void close();
    }

    // ==========================================
    // PART 2: CUSTOM EXCEPTION
    // ==========================================

    static class DataValidationException extends Exception {

        private static final long serialVersionUID = 1L;

        public DataValidationException(String message) {
            super(message);
        }

        public DataValidationException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    // ==========================================
    // PART 3: ABSTRACT BASE CLASS
    // ==========================================

    static abstract class AbstractDataProcessor<T, R> {

        protected final Validator<T> validator;
        protected final Transformer<T, R> transformer;
        protected final DataSink<R> dataSink;

        public AbstractDataProcessor(
                Validator<T> validator,
                Transformer<T, R> transformer,
                DataSink<R> dataSink) {

            this.validator = Objects.requireNonNull(validator);
            this.transformer = Objects.requireNonNull(transformer);
            this.dataSink = Objects.requireNonNull(dataSink);
        }

        public final R process(T data) throws DataValidationException {

            // Step 1: Pre-process
            T preProcessedData = preProcess(data);

            // Step 2: Validate
            if (!validator.validate(preProcessedData)) {
                throw new DataValidationException(
                        "Data validation failed: Input data is invalid."
                );
            }

            // Step 3: Sanitize
            T sanitizedData = sanitize(preProcessedData);

            // Step 4: Transform
            R transformedData = transformer.transform(sanitizedData);

            // Step 5: Post-process
            R processedData = postProcess(transformedData);

            // Step 6: Write processed data
            dataSink.write(processedData);

            // Step 7: Return result
            return processedData;
        }

        protected abstract T preProcess(T data);

        protected abstract T sanitize(T data);

        protected abstract R postProcess(R data);

        public void shutdown() {
            try {
                dataSink.close();
            } catch (RuntimeException e) {
                System.err.println(
                        "Error closing data sink: " + e.getMessage()
                );
            }
        }
    }

    // ==========================================
    // PART 4: CSV VALIDATOR
    // ==========================================

    static class CsvValidator implements Validator<String> {

        @Override
        public boolean validate(String data) {

            return data != null
                    && !data.trim().isEmpty()
                    && data.contains(",");
        }
    }

    // ==========================================
    // PART 5: CSV TRANSFORMER
    // ==========================================

    static class CsvTransformer
            implements Transformer<String, List<String[]>> {

        @Override
        public List<String[]> transform(String data) {

            List<String[]> rows = new ArrayList<>();

            String[] lines = data.split("\\n");

            for (String line : lines) {
                String[] columns = line.split(",", -1);
                rows.add(columns);
            }

            return rows;
        }
    }

    // ==========================================
    // PART 6: CONSOLE DATA SINK
    // ==========================================

    static class ConsoleDataSink
            implements DataSink<List<String[]>> {

        @Override
        public void write(List<String[]> data) {

            for (String[] row : data) {
                System.out.println(String.join("|", row));
            }
        }

        @Override
        public void close() {
            System.out.println("Data sink closed");
        }
    }

    // ==========================================
    // PART 7: CSV DATA PROCESSOR
    // ==========================================

    static class CsvDataProcessor
            extends AbstractDataProcessor<String, List<String[]>> {

        public CsvDataProcessor(
                Validator<String> validator,
                Transformer<String, List<String[]>> transformer,
                DataSink<List<String[]>> dataSink) {

            super(validator, transformer, dataSink);
        }

        @Override
        protected String preProcess(String data) {

            if (data == null) {
                return null;
            }

            return data.trim();
        }

        @Override
        protected String sanitize(String data) {
            return data.replace('\t', ' ');
        }

        @Override
        protected List<String[]> postProcess(List<String[]> data) {

            List<String[]> filteredRows = new ArrayList<>();

            for (String[] row : data) {

                boolean isEmpty = true;

                for (String value : row) {

                    if (!value.trim().isEmpty()) {
                        isEmpty = false;
                        break;
                    }
                }

                if (!isEmpty) {
                    filteredRows.add(row);
                }
            }

            return filteredRows;
        }
    }

    // ==========================================
    // PART 8: DEMONSTRATION CLASS / MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        // Create the required components
        CsvValidator validator = new CsvValidator();

        CsvTransformer transformer = new CsvTransformer();

        ConsoleDataSink sink = new ConsoleDataSink();

        // Create CSV processor
        CsvDataProcessor processor = new CsvDataProcessor(
                validator,
                transformer,
                sink
        );

        // CSV input data
        String csvData =
                "  John,Doe,30\n" +
                        "  Jane,Smith,25\n" +
                        "  ,,\n" +
                        "  Bob,Johnson,40\n";

        try {

            // Process CSV data
            List<String[]> result = processor.process(csvData);

            // Print returned processed data
            System.out.println("\nProcessing Summary:");

            System.out.println("Total rows: " + result.size());

            if (!result.isEmpty()) {
                System.out.println(
                        "First row: " + String.join(", ", result.get(0))
                );
            }

            // Shutdown processor
            processor.shutdown();

            // Test invalid data
            System.out.println("\nTesting invalid data:");

            processor.process(null);

        } catch (DataValidationException e) {

            System.out.println(
                    "Validation Error: " + e.getMessage()
            );
        }
    }
}
