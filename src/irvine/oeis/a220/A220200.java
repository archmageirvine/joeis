package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220200 Number of n X 4 arrays of the minimum value of corresponding elements and their horizontal, vertical or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 n X 4 array.
 * @author Gregory Morse
 */
public class A220200 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220200() {
    super(4, 4, true, true, true, false, false, true);
  }
}
