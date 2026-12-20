package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219920 Number of 7Xn arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 7Xn array.
 * @author Gregory Morse
 */
public class A219920 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219920() {
    super(7, 3, true, true, true, true, true, false);
  }
}
