package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190925 Number of permutations of n copies of 1..6 introduced in order 1..6 with no element equal to another within a distance of 3.
 * @author Gregory Morse
 */
public class A190925 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190925() {
    super(1, 6, 3, true);
  }
}
