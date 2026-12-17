package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219710 Number of n X 4 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 n X 4 array.
 * @author Gregory Morse
 */
public class A219710 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219710() {
    super(4, 4, true, false, false, true, false, true);
  }
}
