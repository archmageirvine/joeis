package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190937 Number of permutations of n copies of 1..8 introduced in order 1..8 with no element equal to another within a distance of 6.
 * @author Gregory Morse
 */
public class A190937 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190937() {
    super(1, 8, 6, true);
  }
}
