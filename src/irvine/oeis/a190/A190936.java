package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190936 Number of permutations of n copies of 1..8 introduced in order 1..8 with no element equal to another within a distance of 5.
 * @author Gregory Morse
 */
public class A190936 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190936() {
    super(1, 8, 5, true);
  }
}
