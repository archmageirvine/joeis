package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220928 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A220928 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220928() {
    super(4, 4, true, true, false, true, false, false);
  }
}
