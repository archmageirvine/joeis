package irvine.oeis.a356;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A356956 Numbers k such that the k-th composition in standard order is a gapless interval (in increasing order).
 * @author Gregory Morse
 */
public class A356956 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A356956() {
    super(1, p -> increasingInterval(p));
  }
}
