package irvine.oeis.a391;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A391623 Positive integers k such that there is more than one nonnegative sequence whose first sums are the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A391623 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A391623() {
    super(1, p -> p.length > 0 && CompositionFirstSums.preimages(p, 0) > 1);
  }
}
