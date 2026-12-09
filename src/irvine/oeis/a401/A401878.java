package irvine.oeis.a401;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A401878 Numbers k such that the k-th composition in standard order has an even number of parts, the first and last of which are equal.
 * @author Gregory Morse
 */
public class A401878 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A401878() {
    super(1, p -> p.length > 0 && (p.length & 1) == 0 && p[0] == p[p.length - 1]);
  }
}
