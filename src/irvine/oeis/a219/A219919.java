package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219919 Number of 6Xn arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 6Xn array.
 * @author Gregory Morse
 */
public class A219919 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219919() {
    super(6, 3, true, true, true, true, true, false);
  }
}
