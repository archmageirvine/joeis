package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219918 Number of 5Xn arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 5Xn array.
 * @author Gregory Morse
 */
public class A219918 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219918() {
    super(5, 3, true, true, true, true, true, false);
  }
}
