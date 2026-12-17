package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220012 Number of 3Xn arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 3Xn array.
 * @author Gregory Morse
 */
public class A220012 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220012() {
    super(3, 4, true, true, false, true, true, false);
  }
}
