package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190928 Number of permutations of n copies of 1..7 introduced in order 1..7 with no element equal to another within a distance of 2.
 * @author Gregory Morse
 */
public class A190928 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190928() {
    super(1, 7, 2, true);
  }
}
