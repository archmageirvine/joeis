package irvine.oeis.a033;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A033697 Theta series of lattice A_2 tensor D_5 (dimension 10, det. 3888, min. norm 4).
 * @author Gregory Morse
 */
public class A033697 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 5, level 12 and character (-3/.).
  // Equality follows by enumerating the tensor Gram form through the Sturm bound 10.

  /** Construct the sequence. */
  public A033697() {
    super(0, 2, new int[] {0, 1, 1, 1, 1, 2, 2, 3, 3, 5}, new long[] {2, 9, 51, 16, -60, 153, 162, -384, 1620, 1296},
      "[1,8;2,5;6,-3]",
      "[1,4;2,1;3,4;6,1]",
      "[1,-1;2,8;3,3]",
      "[2,5;4,8;6,-3]",
      "[1,-2;2,13;3,-2;6,1]",
      "[1,3;3,-1;6,8]",
      "[2,-3;3,8;6,5]",
      "[2,1;4,4;6,1;12,4]",
      "[1,-2;2,1;3,-2;6,13]",
      "[2,-3;6,5;12,8]");
  }
}
