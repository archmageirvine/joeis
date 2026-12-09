package irvine.oeis.a333;

import irvine.oeis.CompositionRankFilter;

/**
 * A333489 Numbers k such that the k-th composition in standard order is an anti-run (no adjacent equal parts).
 * @author Gregory Morse
 */
public class A333489 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A333489() {
    super(1, CompositionRankFilter::isAntiRun);
  }
}
