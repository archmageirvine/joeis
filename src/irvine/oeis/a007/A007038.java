package irvine.oeis.a007;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A007038 Theta series of 20-dimensional lattice R_20 with det 1024 and minimal norm 4.
 * @author Gregory Morse
 */
public class A007038 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 10, level 4 and trivial character.
  // Equality follows by enumerating the Gram form through the Sturm bound 5.

  /** Construct the sequence. */
  public A007038() {
    super(0, 1, new int[] {0, 1, 2, 3, 4}, new long[] {1, 8, 4224, 131072, -32768},
      "[1,8;2,28;4,-16]",
      "[1,32;2,-20;4,8]",
      "[1,-8;2,28]",
      "[1,-16;2,28;4,8]",
      "[1,8;2,-20;4,32]");
  }
}
