package irvine.oeis.a219;

import irvine.oeis.array.SortedMinimumArrays;

/**
 * A219717 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A219717 extends SortedMinimumArrays {

  /** Construct the sequence. */
  public A219717() {
    super(4, 4, false, true, false, true, true, false);
  }
}
