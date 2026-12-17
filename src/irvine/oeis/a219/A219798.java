package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219798 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A219798 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219798() {
    super(4, 4, true, true, true, true, false, true);
  }
}
