package irvine.oeis.a350;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A350356 Numbers k such that the k-th composition in standard order is down/up.
 * @author Gregory Morse
 */
public class A350356 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A350356() {
    super(1, p -> alternating(p, false, true));
  }
}
