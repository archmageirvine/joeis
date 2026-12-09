package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335375 Numbers k such that the k-th composition in standard order (A066099) is neither unimodal nor co-unimodal.
 * @author Gregory Morse
 */
public class A335375 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335375() {
    super(1, p -> !unimodal(p, true) && !unimodal(p, false));
  }
}
