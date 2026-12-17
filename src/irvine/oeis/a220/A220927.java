package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220927 Number of nX3 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..3 nX3 array.
 * @author Gregory Morse
 */
public class A220927 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220927() {
    super(3, 4, true, true, false, true, false, false);
  }
}
