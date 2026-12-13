package irvine.oeis.a390;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A390677 Numbers k such that there is no integer composition whose first sums are the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A390677 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A390677() {
    super(1, p -> p.length > 0 && CompositionFirstSums.preimages(p, 1) == 0);
  }
}
