package com.opl.ans.utils.common;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;


/**
 * @author Sandip Bhetariya
 * 02-Apr-2025
 */
public class DynamicListUtils {

    /**
     * Finds the first match based on a dynamic key or returns a new instance.
     * @param dataList The list of objects.
     * @param keyValue The key to search for.
     * @param newInstanceSupplier Supplier to create a new object if not found.
     * @param keyExtractor Function to extract the key.
     * @return The first matching object or a new instance if not found.
     */
    public static <T, V> T getFirstMatchOrNew(List<T> dataList, V keyValue, Supplier<T> newInstanceSupplier, Function<T, V> keyExtractor) {
        return keyValue == null ? newInstanceSupplier.get() :
                dataList.stream()
                        .filter(data -> keyValue.equals(keyExtractor.apply(data)))
                        .findFirst()
                        .orElse(newInstanceSupplier.get());
    }

    /**
     * Updates an existing object in the list or adds a new one if not found.
     * @param dataList The list of objects.
     * @param keyValue The key to search for.
     * @param newObject The new object to add or update.
     * @param keyExtractor Function to extract the key.
     */
    public static <T, V> void updateOrAddToList(List<T> dataList, V keyValue, T newObject, Function<T, V> keyExtractor) {
        for (int i = 0; i < dataList.size(); i++) {
            if (keyValue.equals(keyExtractor.apply(dataList.get(i)))) {
                dataList.set(i, newObject);
                return;
            }
        }
        dataList.add(newObject);
    }

    /**
     * Filters the list dynamically based on a condition.
     * @param dataList The list of objects.
     * @param filterCondition The condition to filter objects.
     * @return A filtered list.
     */
    public static <T> List<T> getFilteredList(List<T> dataList, Predicate<T> filterCondition) {
        return dataList.stream()
                .filter(filterCondition)
                .collect(Collectors.toList());
    }
}
