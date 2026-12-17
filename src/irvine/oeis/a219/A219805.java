package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219805 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A219805 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219805() {
    super(4, 4, true, true, true, true, true, false);
  }
}
