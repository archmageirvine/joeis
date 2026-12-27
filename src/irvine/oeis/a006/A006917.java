package irvine.oeis.a006;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A006917 Theta series of laminated lattice LAMBDA_13^{max}.
 * @author Gregory Morse
 */
public class A006917 extends EtaProductSumSequence {

  // Barnes-Wall section x/sqrt(2), x_0 = x_2 = x_1+x_3 = 0. Of the eight
  // compatible binary words of RM(1,4), three have all eight ones outside
  // the first four positions, and four have six outside and two inside.
  // Project onto sum x = 0 mod 4 (half the choices for each nonzero word).

  /** Construct the sequence. */
  public A006917() {
    super(0, 2, new int[] {0, 0, 2, 2}, new long[] {1, 1, 768, 512},
      "[1,-24;2,58;4,-19;8,-2]",
      "[1,24;2,-14;4,5;8,-2]",
      "[1,-8;2,10;4,13;8,-2]",
      "[1,-12;2,24;4,-1;8,2]");
  }
}
