package irvine.oeis.a391;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A391622 Numbers k such that there is a unique nonnegative sequence whose first sums are the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A391622 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A391622() {
    super(1, p -> p.length > 0 && CompositionFirstSums.preimages(p, 0) == 1);
  }
}
