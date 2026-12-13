package irvine.oeis.a333;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A333222 Numbers k such that every restriction of the k-th composition in standard order to a subinterval has a different sum.
 * @author Gregory Morse
 */
public class A333222 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A333222() {
    super(1, p -> CompositionParts.uniqueIntervals(p, false));
  }
}
