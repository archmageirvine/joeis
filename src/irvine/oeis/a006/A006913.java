package irvine.oeis.a006;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A006913 Theta series of laminated lattice LAMBDA_12^{mid}.
 * @author Gregory Morse
 */
public class A006913 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 6, level 8 and trivial character.
  // Equality follows by enumerating the Gram form through the Sturm bound 6.

  /** Construct the sequence. */
  public A006913() {
    super(0, 1, new int[] {0, 2, 2, 3, 5}, new long[] {1, 64, 576, -1280, -16384},
      "[2,8;4,12;8,-8]",
      "[4,12]",
      "[1,-8;2,12;4,8]",
      "[2,4;8,8]",
      "[2,-4;8,16]");
  }
}
