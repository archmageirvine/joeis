package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220013 Number of 4 X n arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 4 X n array.
 * @author Gregory Morse
 */
public class A220013 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220013() {
    super(4, 4, true, true, false, true, true, false);
  }
}
