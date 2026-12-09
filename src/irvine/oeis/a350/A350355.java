package irvine.oeis.a350;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A350355 Numbers k such that the k-th composition in standard order is up/down.
 * @author Gregory Morse
 */
public class A350355 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A350355() {
    super(1, p -> alternating(p, true, true));
  }
}
