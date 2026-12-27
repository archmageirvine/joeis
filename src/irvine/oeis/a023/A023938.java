package irvine.oeis.a023;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A023938 Theta series of laminated lattice LAMBDA_15.
 * @author Gregory Morse
 */
public class A023938 extends EtaProductSumSequence {

  // Set one coordinate to zero in the Barnes-Wall construction. The all-even
  // class gives (theta3^15 + theta4^15)/2, and each of 15 nonzero linear
  // binary words contributes theta3^7 theta2^8 / 2. Use theta2^4 = theta3^4 - theta4^4.

  /** Construct the sequence. */
  public A023938() {
    super(0, 2, new int[] {0, 0, 0, 0}, new long[] {16, -30, 15, 1},
      "[1,-30;2,75;4,-30]",
      "[1,-14;2,51;4,-22]",
      "[1,2;2,27;4,-14]",
      "[1,30;2,-15]");
  }
}
