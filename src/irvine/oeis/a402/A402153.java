package irvine.oeis.a402;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionStatisticFilter;

/**
 * A402153 Numbers k such that the reversed k-th composition in standard order covers an initial interval of positive integers but is not a 1-based restricted growth sequence.
 * @author Gregory Morse
 */
public class A402153 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A402153() {
    super(1, p -> p.length > 0 && coversInterval(p, true) && !restrictedGrowth(CompositionParts.reverse(p)));
  }
}
