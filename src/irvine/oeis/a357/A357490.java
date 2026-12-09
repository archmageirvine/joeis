package irvine.oeis.a357;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A357490 Numbers k such that the k-th composition in standard order has integer geometric mean.
 * @author Gregory Morse
 */
public class A357490 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A357490() {
    super(1, p -> integralGeometricMean(p));
  }
}
