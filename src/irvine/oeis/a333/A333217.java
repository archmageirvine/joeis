package irvine.oeis.a333;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A333217 Numbers k such that the k-th composition in standard order covers an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A333217 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A333217() {
    super(1, p -> coversInterval(p, true));
  }
}
