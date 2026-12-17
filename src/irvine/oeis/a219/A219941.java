package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219941 Number of 3 X n arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 3 X n array.
 * @author Gregory Morse
 */
public class A219941 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219941() {
    super(3, 4, false, true, true, false, true, false);
  }
}
