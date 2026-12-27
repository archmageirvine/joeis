package irvine.oeis.a033;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A033698 Theta series of lattice A_2 tensor E_6 (dimension 12, det. 6561, min. norm 4).
 * @author Gregory Morse
 */
public class A033698 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 6, level 9 and trivial character.
  // Equality follows by enumerating the tensor Gram form through the Sturm bound 6.

  /** Construct the sequence. */
  public A033698() {
    super(0, 1, new int[] {0, 1, 2, 3}, new long[] {1, 9, 243, -81},
      "[1,9;3,6;9,-3]",
      "[1,6;3,6]",
      "[1,-6;3,18]",
      "[1,9;3,-6;9,9]");
  }
}
