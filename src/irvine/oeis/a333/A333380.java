package irvine.oeis.a333;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A333380 Numbers k such that the k-th composition in standard order is weakly decreasing and covers an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A333380 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A333380() {
    super(1, p -> ordered(p, 1, false) && coversInterval(p, true));
  }
}
