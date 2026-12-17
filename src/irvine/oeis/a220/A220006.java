package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220006 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A220006 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220006() {
    super(4, 4, true, true, false, true, false, true);
  }
}
