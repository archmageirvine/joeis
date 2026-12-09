package irvine.oeis.a337;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A337460 Numbers k such that the k-th composition in standard order is a non-unimodal triple.
 * @author Gregory Morse
 */
public class A337460 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A337460() {
    super(1, p -> p.length == 3 && !unimodal(p, true));
  }
}
