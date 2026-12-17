package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219942 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A219942 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219942() {
    super(4, 4, false, true, true, false, true, false);
  }
}
