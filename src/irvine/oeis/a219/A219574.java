package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219574 Number of n X 4 arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 n X 4 array.
 * @author Gregory Morse
 */
public class A219574 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219574() {
    super(4, 4, true, true, false, false, false, true);
  }
}
