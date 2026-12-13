package irvine.oeis.a390;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A390676 Numbers k such that there exists a composition whose first sums are the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A390676 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A390676() {
    super(1, p -> p.length == 0 || CompositionFirstSums.preimages(p, 1) > 0);
  }
}
