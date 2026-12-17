package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219935 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A219935 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219935() {
    super(4, 4, true, false, true, false, false, true);
  }
}
