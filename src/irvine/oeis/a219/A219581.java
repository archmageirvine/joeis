package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219581 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A219581 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219581() {
    super(4, 4, true, true, false, false, true, false);
  }
}
