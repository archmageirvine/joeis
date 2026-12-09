package irvine.oeis.a345;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A345167 Numbers k such that the k-th composition in standard order is alternating.
 * @author Gregory Morse
 */
public class A345167 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A345167() {
    super(1, p -> isAlternating(p, true));
  }
}
