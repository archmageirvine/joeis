package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335485 Numbers k such that the k-th composition in standard order (A066099) is not weakly decreasing.
 * @author Gregory Morse
 */
public class A335485 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335485() {
    super(1, p -> !ordered(p, 1, false));
  }
}
