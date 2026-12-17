package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219716 Number of 3Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 3Xn array.
 * @author Gregory Morse
 */
public class A219716 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219716() {
    super(3, 4, false, true, false, true, true, false);
  }
}
