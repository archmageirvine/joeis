package irvine.oeis.a006;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A006914 Theta series of laminated lattice LAMBDA_12^{max}.
 * @author Gregory Morse
 */
public class A006914 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 6, level 4 and trivial character.
  // Equality follows by enumerating the published modular form through the Sturm bound 3.

  /** Construct the sequence. */
  public A006914() {
    super(0, 1, new int[] {0, 1, 2}, new long[] {1, -8, 512},
      "[1,-8;2,36;4,-16]",
      "[1,16;2,-12;4,8]",
      "[1,-8;2,12;4,8]");
  }
}
