package aoC_2024_Day_4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.HashSet;
import java.util.Set;

public class Main {
	
	public static void main(String[] args) {
		Path filePath = Paths.get("f:\\Documents\\AoC 2024 Day 4 input.txt");
		try {
			List<String> horizontalLines = Files.readAllLines(filePath);
			List<String> verticalLines = new ArrayList<>(140);
			for (int i = 0; i < 140; i++) { // i is horizontal index x
				StringBuilder sb = new StringBuilder(140);
				for (int j = 0; j < 140; j++) // j is vertical index y
					sb.append(horizontalLines.get(j).charAt(i));
				verticalLines.add(sb.toString());
			}
			List<String> descendingLines = constructDescendingLines(horizontalLines);
			List<String> ascendingLines = constructAscendingLines(horizontalLines);
			Pattern matchPattern = Pattern.compile("(?=XMAS)|(?=SAMX)");
			int count = 0;
			count += parseLines(horizontalLines, matchPattern);
			count += parseLines(verticalLines, matchPattern);
			count += parseLines(descendingLines, matchPattern);
			count += parseLines(ascendingLines, matchPattern);
			System.out.println("XMAS or SMAX: " + count + " matches.");
			Set<Coordinate> coordinates = findACoordinates(horizontalLines);
			int secondCount = getCrossMASCount(horizontalLines, coordinates);
			System.out.println("X-MAS: " + secondCount + " counts.");
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	private static int getCrossMASCount(List<String> horizontalLines, Set<Coordinate> coordinates) {
		int secondCount = 0;
		for (Coordinate coordinate : coordinates) {
			int x = coordinate.x;
			int y = coordinate.y;
			boolean ascendingDiagonal = false;
			boolean descendingDiagonal = false;
			
			char nWChar = horizontalLines.get(y - 1).charAt(x - 1);
			char sEChar = horizontalLines.get(y + 1).charAt(x + 1);
			if ((nWChar == 'M' && sEChar == 'S') || (nWChar == 'S' && sEChar == 'M')) {
				descendingDiagonal = true;
			}
			
			char sWChar = horizontalLines.get(y + 1).charAt(x - 1);
			char nEChar = horizontalLines.get(y - 1).charAt(x + 1);
			if ((sWChar == 'M' && nEChar == 'S') || (sWChar == 'S' && nEChar == 'M')) {
				ascendingDiagonal = true;
			}
			if (ascendingDiagonal && descendingDiagonal) {
				secondCount++;
			}
		}
		return secondCount;
	}

	private static Set<Coordinate> findACoordinates(List<String> horizontalLines) {
		Set<Coordinate> coordinates = new HashSet<>();
		for (int y = 1; y < 139; y++) {
			String line = horizontalLines.get(y);
			Pattern aPattern = Pattern.compile("A");
			Matcher aMatcher = aPattern.matcher(line);
			while (aMatcher.find()) {
				int x = aMatcher.start();
				if (x < 138 && x > 0) {
					coordinates.add(new Coordinate(x, y));
				}
			}
		}
		return coordinates;
	}

	private static int parseLines(List<String> lines, Pattern matchPattern) {
		int count = 0;
		for (String line : lines) {
			Matcher matcher = matchPattern.matcher(line);
			while (matcher.find()) {
				count++;
			}
		}
		return count;
	}

	private static List<String> constructAscendingLines(List<String> horizontalLines) {
		List<String> ascendingLines = new ArrayList<>();
		int v = 139, h = 139;
		while (h >= 0) {			
			int x = h, y = v;
			StringBuilder sb = new StringBuilder(140-h);
			while (x < 140 && y >= 0) {
				sb.append(horizontalLines.get(y).charAt(x));
				x++;
				y--;
			}
			ascendingLines.add(sb.toString());
			h--;
		}
		// Reset h to 0 to keep index in bounds
		h = 0;
		// Set v to 138 to avoid diagonal starting at 0,139
		v = 138;
		while (v >= 0) {
			int x = h, y = v;
			StringBuilder sb = new StringBuilder(140-h);
			while (x < 140 && y >= 0) {
				sb.append(horizontalLines.get(y).charAt(x));
				x++;
				y--;
			}
			ascendingLines.add(sb.toString());
			v--;
		}
		return ascendingLines;
	}

	private static List<String> constructDescendingLines(List<String> horizontalLines) {
		List<String> descendingLines = new ArrayList<>();
		int v = 0, h = 139;
		while (h >= 0) {
			int x = h, y = v;
			StringBuilder sb = new StringBuilder(140-h);
			while (x < 140 && y < 140) {
				sb.append(horizontalLines.get(y).charAt(x));
				x++;
				y++;
			}
			descendingLines.add(sb.toString());
			h--;
		}
		// Reset h to 0 to keep index in bounds 
		h = 0;
		// Set v to 1 to avoid diagonal starting at 0,0
		v++;
		while (v < 140) {
			int x = h, y = v;
			StringBuilder sb = new StringBuilder(140-h);
			while (x < 140 && y < 140) {
				sb.append(horizontalLines.get(y).charAt(x));
				x++;
				y++;
			}
			descendingLines.add(sb.toString());
			v++;			
		}
		return descendingLines;
	}
	
	private record Coordinate(int x, int y) {
		@Override
		public boolean equals(Object o) {
			if (o == null) {
				return false;
			}
			if (o instanceof Coordinate) {
				Coordinate c = (Coordinate) o;
				return c.x() == x && c.y() == y;
			}
			return false;
		}
		
		@Override
		public int hashCode() {
			return 874 * (x + 10000 * y);
		}
	}

}
