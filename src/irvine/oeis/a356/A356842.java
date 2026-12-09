package irvine.oeis.a356;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A356842 Numbers k such that the k-th composition in standard order does not cover an interval of positive integers (not gapless).
 * @author Gregory Morse
 */
public class A356842 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A356842() {
    super(1, p -> !coversInterval(p, false));
  }
}
