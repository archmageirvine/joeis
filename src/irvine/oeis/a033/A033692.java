package irvine.oeis.a033;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A033692 Theta series of lattice D_4 tensor D_4 (dimension 16, det. 65536, min. norm 4).
 * @author Gregory Morse
 */
public class A033692 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 8, level 4 and trivial character.
  // Equality follows by enumerating the tensor Gram form through the Sturm bound 4.

  /** Construct the sequence. */
  public A033692() {
    super(0, 1, new int[] {0, 2, 2}, new long[] {1, 256, 64},
      "[2,32;4,-16]",
      "[1,-16;2,32]",
      "[1,16;2,-16;4,16]");
  }
}
