package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220039 Number of n X 3 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 nX3 array.
 * @author Gregory Morse
 */
public class A220039 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220039() {
    super(3, 4, true, false, true, true, false, true);
  }
}
