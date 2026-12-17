package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219456 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A219456 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219456() {
    super(4, 4, true, true, true, true, false, false);
  }
}
