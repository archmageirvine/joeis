package irvine.oeis.a006;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A006912 Theta series of laminated lattice LAMBDA_12^{min}.
 * @author Gregory Morse
 */
public class A006912 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 6, level 8 and trivial character.
  // Equality follows by enumerating the Gram form through the Sturm bound 6.

  /** Construct the sequence. */
  public A006912() {
    super(0, 4, new int[] {0, 0, 1, 2, 2}, new long[] {1, 3, 56, 128, 2048},
      "[1,8;2,12;4,-8]",
      "[1,16;4,-4]",
      "[2,12]",
      "[1,8;2,-12;4,16]",
      "[1,-8;2,12;4,8]");
  }
}
