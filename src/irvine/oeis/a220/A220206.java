package irvine.oeis.a220;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A220206 Number of 3 X n arrays of the minimum value of corresponding elements and their horizontal, vertical or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 3 X n array.
 * @author Gregory Morse
 */
public class A220206 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A220206() {
    super(3, 4, true, true, true, false, true, false);
  }
}
