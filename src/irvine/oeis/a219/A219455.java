package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219455 Number of nX3 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..3 nX3 array.
 * @author Gregory Morse
 */
public class A219455 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219455() {
    super(3, 4, true, true, true, true, false, false);
  }
}
