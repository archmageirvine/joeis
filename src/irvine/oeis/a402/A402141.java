package irvine.oeis.a402;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A402141 Numbers k such that the k-th composition in standard order is not a 1-based restricted growth sequence.
 * @author Gregory Morse
 */
public class A402141 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A402141() {
    super(1, p -> p.length > 0 && !restrictedGrowth(p));
  }
}
