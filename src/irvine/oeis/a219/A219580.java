package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219580 Number of 3 X n arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 3 X n array.
 * @author Gregory Morse
 */
public class A219580 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219580() {
    super(3, 4, true, true, false, false, true, false);
  }
}
