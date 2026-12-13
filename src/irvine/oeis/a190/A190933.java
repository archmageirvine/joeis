package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190933 Number of permutations of n copies of 1..8 introduced in order 1..8 with no element equal to another within a distance of 2.
 * @author Gregory Morse
 */
public class A190933 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190933() {
    super(1, 8, 2, true);
  }
}
