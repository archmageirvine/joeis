package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220040 Number of n X 4 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 n X 4 array.
 * @author Gregory Morse
 */
public class A220040 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220040() {
    super(4, 4, true, false, true, true, false, true);
  }
}
