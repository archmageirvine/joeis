package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190924 Number of permutations of n copies of 1..6 introduced in order 1..6 with no element equal to another within a distance of 2.
 * @author Gregory Morse
 */
public class A190924 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190924() {
    super(1, 6, 2, true);
  }
}
