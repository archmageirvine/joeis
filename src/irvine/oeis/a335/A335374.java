package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335374 Numbers k such that the k-th composition in standard order (A066099) is not co-unimodal.
 * @author Gregory Morse
 */
public class A335374 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335374() {
    super(1, p -> !unimodal(p, false));
  }
}
