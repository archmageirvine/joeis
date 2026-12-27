package irvine.oeis.a023;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A023940 Theta series of laminated lattice LAMBDA_18.
 * @author Gregory Morse
 */
public class A023940 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 9, level 6 and character (-3/.).
  // The eta basis has successive orders at infinity. Compare through the Sturm bound 9
  // with the section of the Leech lattice perpendicular to sqrt(2) E6.

  /** Construct the sequence. */
  public A023940() {
    super(0, 1, new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new long[] {1, -18, 7488, 86304, 399456, 130752, 956928, -488448, -73728, -32768},
      "[1,-18;2,9;3,54;6,-27]",
      "[1,-15;2,6;3,45;6,-18]",
      "[1,-12;2,3;3,36;6,-9]",
      "[1,-9;3,27]",
      "[1,-6;2,-3;3,18;6,9]",
      "[1,-3;2,-6;3,9;6,18]",
      "[2,-9;6,27]",
      "[1,3;2,-12;3,-9;6,36]",
      "[1,6;2,-15;3,-18;6,45]",
      "[1,9;2,-18;3,-27;6,54]");
  }
}
