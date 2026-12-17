package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220046 Number of 3Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 3Xn array.
 * @author Gregory Morse
 */
public class A220046 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220046() {
    super(3, 4, false, true, true, true, true, false);
  }
}
