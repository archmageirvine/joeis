package irvine.oeis.a350;

import irvine.oeis.BinomialProductPeaks.UniquenessIndices;

/**
 * A350395 Numbers m such that a term with the largest coefficient in Product_{k=1..m} (1 + x^k) is unique.
 * @author Gregory Morse
 */
public class A350395 extends UniquenessIndices {

  /** Construct the sequence. */
  public A350395() {
    super(true);
  }
}
