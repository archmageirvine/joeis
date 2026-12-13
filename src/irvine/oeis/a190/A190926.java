package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190926 Number of permutations of n copies of 1..6 introduced in order 1..6 with no element equal to another within a distance of 4.
 * @author Gregory Morse
 */
public class A190926 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190926() {
    super(1, 6, 4, true);
  }
}
