package irvine.oeis.a402;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A402143 Numbers k such that the k-th composition in standard order covers an initial interval of positive integers but is not a 1-based restricted growth sequence.
 * @author Gregory Morse
 */
public class A402143 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A402143() {
    super(1, p -> p.length > 0 && coversInterval(p, true) && !restrictedGrowth(p));
  }
}
