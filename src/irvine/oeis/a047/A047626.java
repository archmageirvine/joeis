package irvine.oeis.a047;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A047626 Theta series of 14-dimensional integral laminated lattice LAMBDA14.3 with minimal norm 4.
 * @author Gregory Morse
 */
public class A047626 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 7, level 4 and character (-4/.).
  // Equality follows by enumerating the Gram form through the Sturm bound 3.

  /** Construct the sequence. */
  public A047626() {
    super(0, 1, new int[] {0, 1, 2, 3}, new long[] {1, 20, 1280, 16384},
      "[1,20;2,-2;4,-4]",
      "[1,12;2,-2;4,4]",
      "[1,4;2,-2;4,12]",
      "[1,-4;2,-2;4,20]");
  }
}
