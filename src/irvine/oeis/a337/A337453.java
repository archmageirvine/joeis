package irvine.oeis.a337;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A337453 Numbers k such that the k-th composition in standard order is an ordered triple of distinct positive integers.
 * @author Gregory Morse
 */
public class A337453 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A337453() {
    super(1, p -> p.length == 3 && p[0] != p[1] && p[0] != p[2] && p[1] != p[2]);
  }
}
