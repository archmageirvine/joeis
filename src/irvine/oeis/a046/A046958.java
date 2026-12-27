package irvine.oeis.a046;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A046958 Theta series of 14-dimensional integral laminated lattice LAMBDA14.2 with minimal norm 4.
 * @author Gregory Morse
 */
public class A046958 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 7, level 8 and character (-4/.).
  // Equality follows by enumerating the Gram form through the Sturm bound 7.

  /** Construct the sequence. */
  public A046958() {
    super(0, 1, new int[] {0, 2, 2, 3, 3, 5}, new long[] {1, 64, 1184, 16384, 4096, -16384},
      "[2,20;4,-2;8,-4]",
      "[1,-4;2,10;4,8]",
      "[1,8;4,2;8,4]",
      "[1,-4;2,-2;4,20]",
      "[1,4;2,2;8,8]",
      "[1,4;2,-6;8,16]");
  }
}
