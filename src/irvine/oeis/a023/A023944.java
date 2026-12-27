package irvine.oeis.a023;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A023944 Theta series of laminated lattice LAMBDA_22.
 * @author Gregory Morse
 */
public class A023944 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 11, level 6 and character (-3/.).
  // The eta basis has successive orders at infinity. Compare through the Sturm bound 11
  // with the two-vector section of the Leech lattice (Leech shells are spherical 11-designs).

  /** Construct the sequence. */
  public A023944() {
    super(0, 1, new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11}, new long[] {1, -22, 50050, 2023032, 16694304, 46371072, 70853376, 31054848, 33521664, -5046272, -5767168, -2097152},
      "[1,-22;2,11;3,66;6,-33]",
      "[1,-19;2,8;3,57;6,-24]",
      "[1,-16;2,5;3,48;6,-15]",
      "[1,-13;2,2;3,39;6,-6]",
      "[1,-10;2,-1;3,30;6,3]",
      "[1,-7;2,-4;3,21;6,12]",
      "[1,-4;2,-7;3,12;6,21]",
      "[1,-1;2,-10;3,3;6,30]",
      "[1,2;2,-13;3,-6;6,39]",
      "[1,5;2,-16;3,-15;6,48]",
      "[1,8;2,-19;3,-24;6,57]",
      "[1,11;2,-22;3,-33;6,66]");
  }
}
