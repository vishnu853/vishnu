package coreUtilities.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.Iterator;

public class FileOperations 
{
	public JSONParser jsonParser;
	public JSONObject jsonObject;
	public Fillo fillo;
	public Connection connection;
	public Properties properties;
	
	
	/**
	 * This method is useful to read the JSON file which must be simple in structure
	 * @param file - {@link String} JSON file location
	 * @param readQuery - {@link String} - The main parent node
	 * @return {@link Map}
	 * @throws FilloException
	 */
	@SuppressWarnings("unchecked")
	public Map<String, String> readJson(String file, String jsonNode) throws FileNotFoundException, IOException, ParseException
	{
		
		Map<String, String> dataMap=new HashMap<>();
		FileInputStream fileInputStream = new FileInputStream(new File(file));
		
		Workbook workbook=WorkbookFactory.create(fileInputStream);
		
		Sheet sheet=workbook.getSheet(jsonNode);
		
		for(Row row: sheet)
		{
			Cell keyCell = row.getCell(0);
			Cell valueCell = row.getCell(1);
			
			if (keyCell !=null && valueCell !=null) 
			{
				if(keyCell.getCellType() !=CellType.STRING)
				{
					keyCell.setCellType(CellType.STRING);
				}
				if(valueCell.getCellType() !=CellType.STRING)
				{
					valueCell.setCellType(CellType.STRING);
				}
				dataMap.put(keyCell.getStringCellValue(), valueCell.getStringCellValue());
			}
		}
		workbook.close();
		fileInputStream.close();
		return dataMap;
	}
	
}