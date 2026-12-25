package irvine.oeis.a350;

import irvine.oeis.BinomialProductPeaks.UniquenessIndices;

/**
 * A350396 Numbers m such that there are two or more terms with the largest coefficient in Product_{k=1..m} (1 + x^k).
 * @author Gregory Morse
 */
public class A350396 extends UniquenessIndices {

  /** Construct the sequence. */
  public A350396() {
    super(false);
  }
}
