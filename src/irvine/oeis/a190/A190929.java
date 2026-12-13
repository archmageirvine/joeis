package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190929 Number of permutations of n copies of 1..7 introduced in order 1..7 with no element equal to another within a distance of 3.
 * @author Gregory Morse
 */
public class A190929 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190929() {
    super(1, 7, 3, true);
  }
}
