package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219709 Number of nX3 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 nX3 array.
 * @author Gregory Morse
 */
public class A219709 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219709() {
    super(3, 4, true, false, false, true, false, true);
  }
}
