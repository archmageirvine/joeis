package irvine.oeis.a333;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A333379 Numbers k such that the k-th composition in standard order is weakly increasing and covers an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A333379 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A333379() {
    super(1, p -> ordered(p, 1, true) && coversInterval(p, true));
  }
}
