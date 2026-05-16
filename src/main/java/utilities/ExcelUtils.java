package utilities;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ExcelUtils {
    private ExcelUtils() {
    }

    public static List<Map<String, String>> readSheet(String classpathFile, String sheetName) {
        try (InputStream stream = ExcelUtils.class.getClassLoader().getResourceAsStream(classpathFile)) {
            if (stream == null) {
                throw new IllegalArgumentException("Excel file not found: " + classpathFile);
            }
            try (Workbook workbook = new XSSFWorkbook(stream)) {
                Sheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) {
                    throw new IllegalArgumentException("Sheet not found: " + sheetName);
                }
                return toRows(sheet);
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read Excel data: " + classpathFile, exception);
        }
    }

    private static List<Map<String, String>> toRows(Sheet sheet) {
        DataFormatter formatter = new DataFormatter();
        List<String> headers = new ArrayList<>();
        Row headerRow = sheet.getRow(0);
        for (Cell cell : headerRow) {
            headers.add(formatter.formatCellValue(cell));
        }

        List<Map<String, String>> rows = new ArrayList<>();
        for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                continue;
            }
            Map<String, String> values = new LinkedHashMap<>();
            for (int columnIndex = 0; columnIndex < headers.size(); columnIndex++) {
                values.put(headers.get(columnIndex), formatter.formatCellValue(row.getCell(columnIndex)));
            }
            rows.add(values);
        }
        return rows;
    }
}
