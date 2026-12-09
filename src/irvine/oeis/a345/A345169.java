package irvine.oeis.a345;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A345169 Numbers k such that the k-th composition in standard order is a non-alternating anti-run.
 * @author Gregory Morse
 */
public class A345169 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A345169() {
    super(1, p -> !isAlternating(p, true) && isAntiRun(p));
  }
}
