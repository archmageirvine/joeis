package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219831 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A219831 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219831() {
    super(4, 4, false, true, true, true, false, false);
  }
}
