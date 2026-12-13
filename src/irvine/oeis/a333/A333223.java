package irvine.oeis.a333;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A333223 Numbers k such that every distinct consecutive subsequence of the k-th composition in standard order has a different sum.
 * @author Gregory Morse
 */
public class A333223 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A333223() {
    super(1, p -> CompositionParts.uniqueIntervals(p, true));
  }
}
