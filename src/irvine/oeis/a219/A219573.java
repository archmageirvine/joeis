package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219573 Number of nX3 arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 nX3 array.
 * @author Gregory Morse
 */
public class A219573 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219573() {
    super(3, 4, true, true, false, false, false, true);
  }
}
