package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219823 Number of n X 3 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..3 n X 3 array.
 * @author Gregory Morse
 */
public class A219823 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219823() {
    super(3, 4, true, false, true, true, false, false);
  }
}
