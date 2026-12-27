package irvine.oeis.a047;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A047627 Theta series of 14-dimensional integral laminated lattice LAMBDA14.4 with minimal norm 4.
 * @author Gregory Morse
 */
public class A047627 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 7, level 32 and character (-4/.).
  // Match coefficients through the Sturm bound 28 by splitting the Gram lattice
  // into 1024 cosets of an orthogonal frame of norms 4 (13 times) and 16.

  /** Construct the sequence. */
  public A047627() {
    super(0, 8, new int[] {2, 6, 0, 1, 0, 0, 4, 2, 12, 3, 0, 0}, new long[] {-12680, -2711552, -317, -704, 96, 4, 1038592, 33408, -7340032, 114688, 1902, -1677},
      "[4,24;8,-14;16,4]",
      "[4,-16;8,34;16,-4]",
      "[2,28;4,-14]",
      "[1,-12;2,34;4,-8]",
      "[1,-8;4,42;8,-20]",
      "[1,16;8,-2]",
      "[2,-12;4,22;8,4]",
      "[4,-8;8,34;16,-12]",
      "[4,-4;8,-2;16,20]",
      "[1,4;2,-14;4,24]",
      "[2,12;4,10;8,-8]",
      "[2,4;4,22;8,-12]");
  }
}
