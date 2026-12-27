package irvine.oeis.a006;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A006915 Theta series of laminated lattice LAMBDA_13^{min}.
 * @author Gregory Morse
 */
public class A006915 extends EtaProductSumSequence {

  // Barnes-Wall section x/sqrt(2), x mod 2 in RM(1,4), sum x = 0 mod 4,
  // x_0 = x_1+x_2+x_3 = x_1+x_4+x_5 = 0. Split by the binary word and
  // x_1 mod 4, using 2*x_2+x_1 and 2*x_4+x_1 to diagonalize the two triples.

  /** Construct the sequence. */
  public A006915() {
    super(0, 2, new int[] {0, 0, 2, 2, 2, 2, 3, 3, 3, 4, 5}, new long[] {1, 1, 256, 512, 128, 512, 8, -8, 64, 1024, 2048},
      "[1,-20;2,46;4,-10;8,-6;16,5;32,-2]",
      "[1,20;2,-14;4,10;8,-6;16,5;32,-2]",
      "[1,-4;2,-2;4,22;8,-6;16,5;32,-2]",
      "[1,-8;2,12;4,8;8,-2;16,5;32,-2]",
      "[1,-12;2,26;4,-6;8,2;16,5;32,-2]",
      "[1,-12;2,24;4,-1;8,2]",
      "[1,-20;2,50;4,-22;8,4;16,-1;32,2]",
      "[1,20;2,-10;4,-2;8,4;16,-1;32,2]",
      "[1,-12;2,22;4,6;8,-4;16,-1;32,2]",
      "[1,-8;2,12;4,8;16,-1;32,2]",
      "[1,-4;2,2;4,10;8,4;16,-1;32,2]");
  }
}
