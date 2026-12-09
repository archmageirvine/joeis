package irvine.oeis.a402;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A402139 Numbers k such that the k-th composition in standard order is a 1-based restricted growth sequence.
 * @author Gregory Morse
 */
public class A402139 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A402139() {
    super(1, p -> restrictedGrowth(p));
  }
}
