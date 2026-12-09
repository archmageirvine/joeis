package irvine.oeis.a401;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A401974 Numbers k such that the k-th composition in standard order has unequal first and last parts.
 * @author Gregory Morse
 */
public class A401974 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A401974() {
    super(1, p -> p.length > 0 && p[0] != p[p.length - 1]);
  }
}
