package irvine.oeis.a033;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A033696 Theta series of lattice D_3 tensor D_4 (dimension 12, det. 16384, min. norm 4).
 * @author Gregory Morse
 */
public class A033696 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 6, level 8 and trivial character.
  // Equality follows by enumerating the tensor Gram form through the Sturm bound 6.

  /** Construct the sequence. */
  public A033696() {
    super(0, 1, new int[] {0, 2, 2, 2}, new long[] {1, 32, 128, -8},
      "[2,8;4,12;8,-8]",
      "[1,8;2,-12;4,16]",
      "[1,-8;2,12;4,8]",
      "[2,16;4,-12;8,8]");
  }
}
