package tools;

import java.util.Arrays;

public class ArrayTools {
	public static <T> T[] addAll(T[] array1, T[] array2) {
		T[] array = Arrays.copyOf(
			array1,
			array1.length + array2.length
		);
		
		System.arraycopy(array2, 0, array, array1.length, array2.length);
		
		return array;
	}
	
	public static <T> int countNonNulls(T[] array) {
		int len = 0;
		
		for(int i = 0; i < array.length; i++) {
			if(array[i] != null) {
				len++;
			}
		}
		
		return len;
	}
}
