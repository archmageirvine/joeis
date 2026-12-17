package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220047 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A220047 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220047() {
    super(4, 4, false, true, true, true, true, false);
  }
}
