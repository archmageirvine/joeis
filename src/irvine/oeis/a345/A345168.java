package irvine.oeis.a345;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A345168 Numbers k such that the k-th composition in standard order is not alternating.
 * @author Gregory Morse
 */
public class A345168 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A345168() {
    super(1, p -> !isAlternating(p, true));
  }
}
