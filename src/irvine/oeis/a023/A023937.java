package irvine.oeis.a023;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A023937 Theta series of laminated lattice LAMBDA_14.
 * @author Gregory Morse
 */
public class A023937 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 7, level 12 and character (-3/.).
  // Compare through the Sturm bound 14 in the Barnes-Wall model of the section:
  // x/sqrt(2), x mod 2 in RM(1,4), sum x = 0 mod 4, x_0 = x_1+x_2+x_3 = 0.

  /** Construct the sequence. */
  public A023937() {
    super(0, 1, new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new long[] {
      1, -14, 1492, -4120, 9848, -102256, 420000, -890112, 1413888, -1984000, 1879040, -557056, -573440, 458752, -131072},
      "[1,-14;2,7;3,42;6,-21]",
      "[1,-13;2,7;3,39;4,-1;6,-21;12,3]",
      "[1,-12;2,7;3,36;4,-2;6,-21;12,6]",
      "[1,-11;2,7;3,33;4,-3;6,-21;12,9]",
      "[1,-10;2,7;3,30;4,-4;6,-21;12,12]",
      "[1,-9;2,7;3,27;4,-5;6,-21;12,15]",
      "[1,-8;2,7;3,24;4,-6;6,-21;12,18]",
      "[1,-7;2,7;3,21;4,-7;6,-21;12,21]",
      "[1,-6;2,7;3,18;4,-8;6,-21;12,24]",
      "[1,-5;2,7;3,15;4,-9;6,-21;12,27]",
      "[1,-4;2,7;3,12;4,-10;6,-21;12,30]",
      "[1,-3;2,7;3,9;4,-11;6,-21;12,33]",
      "[1,-2;2,7;3,6;4,-12;6,-21;12,36]",
      "[1,-1;2,7;3,3;4,-13;6,-21;12,39]",
      "[2,7;4,-14;6,-21;12,42]");
  }
}
