package irvine.oeis.a006;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A006916 Theta series of laminated lattice LAMBDA_13^{mid}.
 * @author Gregory Morse
 */
public class A006916 extends EtaProductSumSequence {

  // After multiplication by theta_3(q^2), both sides have weight 7, level 8 and character (-4/.).
  // Equality follows by enumerating the Gram form through the Sturm bound 7.

  /** Construct the sequence. */
  public A006916() {
    super(0, 1, new int[] {0, 2, 2, 3, 3}, new long[] {1, 512, 384, -512, -768},
      "[2,6;4,17;8,-10]",
      "[1,-12;2,24;4,-1;8,2]",
      "[1,-4;2,12;4,3;8,2]",
      "[1,4;2,-12;4,19;8,2]",
      "[2,2;4,5;8,6]");
  }
}
