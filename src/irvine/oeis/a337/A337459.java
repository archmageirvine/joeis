package irvine.oeis.a337;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A337459 Numbers k such that the k-th composition in standard order is a unimodal triple.
 * @author Gregory Morse
 */
public class A337459 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A337459() {
    super(1, p -> p.length == 3 && unimodal(p, true));
  }
}
