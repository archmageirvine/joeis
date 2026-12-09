package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335486 Numbers k such that the k-th composition in standard order (A066099) is not weakly increasing.
 * @author Gregory Morse
 */
public class A335486 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335486() {
    super(1, p -> !ordered(p, 1, true));
  }
}
