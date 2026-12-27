package irvine.oeis.a033;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A033699 Theta series of lattice A_2 tensor E_7 (dimension 14, determinant 8748, minimal norm 4).
 * @author Gregory Morse
 */
public class A033699 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 7, level 6 and character (-3/.).
  // Equality follows by enumerating the tensor Gram form through the Sturm bound 7.

  /** Construct the sequence. */
  public A033699() {
    super(0, 1, new int[] {0, 2, 2, 3}, new long[] {1, 3, 384, -128},
      "[2,9;3,16;6,-11]",
      "[1,16;2,-11;6,9]",
      "[1,-11;2,16;3,9]",
      "[1,9;3,-11;6,16]");
  }
}
