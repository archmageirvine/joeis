package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220207 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, vertical or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A220207 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220207() {
    super(4, 4, true, true, true, false, true, false);
  }
}
