package main;

import java.util.*;


public class RearrangeNumbers {

  public static void main(String[] args) {
    ArrayList<String> list = new ArrayList<>();
    list.addAll(Arrays.asList("Red","Yellow","Orange","Yellow"));
    ArrayList<ArrayList<String>> allOrders = rearrangeGroup(list);
    /*
    The size of the allOrders ArrayList is equal to list.size() factorial.
     */
    System.out.println("Size of array " + allOrders.size());
    for (ArrayList<String> order : allOrders) {
      for (String word : order)
        System.out.print(word + " ");
      System.out.println();
    }
  }


  /**
   * Re-arranges the items in a list such that they appear in all possible
   *combinations. It does this by moving the item at position 0 through all
   * the indices of the list while maintaining the relative arrangement of the other
   * items in the list. This ensures that each combination is unique, since the index of the
   * item we're moving plus the relative arrangement of the other items will always be unique.
   * @param list The list containing the items. If it contains duplicates, they are removed.
   * @return An ArrayList of ArrayList<T> containing all the combinations
   * @param <T>
   */
  private static <T> ArrayList<ArrayList<T>> rearrange(ArrayList<T> list) {

    /*
    Index of the item that will be moved. Using 0 simplifies the rest of the logic, and is likely
    the only way to write the algorithm.
    */
    List<T> noDuplicates = list.stream().distinct().toList();
    list = new ArrayList<>(noDuplicates) ;
    Integer pivotPos = 0;
    T displacer = list.get(pivotPos);
    Integer displacerIndex = pivotPos;

    ArrayList<ArrayList<T>> combinations = new ArrayList<>();

    for (int i = 0; i < list.size(); i++) {
      Integer indexOfDisplaced = i;
      T displaced = list.get(indexOfDisplaced);
      ArrayList<T> clone = new ArrayList(list);
      clone.set(indexOfDisplaced, displacer);
      clone.set(displacerIndex, displaced);
      displacerIndex = indexOfDisplaced;
      combinations.add(clone);
      list = clone;
    }

    return combinations;

  }

  /**
   * Uses recursion to create a list of all combinations of items in a list.
   * @param items
   * @return
   * @param <T>
   */
  private static <T> ArrayList<ArrayList<T>> rearrangeGroup(ArrayList<T> items) {
    List<T> noDuplicates = items.stream().distinct().toList();
    items = new ArrayList<>(noDuplicates) ;

    if (items.size() == 1) {
      ArrayList<ArrayList<T>> one = new ArrayList<>();
      one.add(items);
      return one;
    }

    if (items.size() == 2) {
      ArrayList<ArrayList<T>> allCombinationsOfTwoItems = rearrange(items);
      return allCombinationsOfTwoItems;
    } else {

      /*
      Remove the last item in the list and store it extraItem. We will use it later.
       */
      T extraItem = items.get(items.size() - 1);
      items.remove(extraItem);
      ArrayList<T> slimmedItems = items;

      /*
      This rearrangeGroup call will recurse until slimmedItems.size() == 2. At that point, it will
      return an ArrayList containing 2 ArrayList<T>. combinations is the result of calling rearrange on
      a list of size 2 .
       */
      ArrayList<ArrayList<T>> combinations = rearrangeGroup(slimmedItems);

      /*
      After obtaining the result of rearrangeGroup, prepend extraItem to each item in the combinations ArrayList.
      withExtra is the ArrayList that will contain all the combinations after prepending extraItem to each item in
      combinations. extraItem must be pre-pended, not appended. I'm not 100% sure why.
       */
      ArrayList<ArrayList<T>> withExtra = new ArrayList<>();
      for (ArrayList<T> combination : combinations) {
        combination.addFirst(extraItem);
        ArrayList<ArrayList<T>> withExtraAdded = rearrange(combination);
        for (ArrayList<T> eachWithExtra : withExtraAdded) {
          withExtra.add(eachWithExtra);
        }
      }
      return withExtra;

    }
  }

}


