package irvine.oeis.a392;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A392709 Numbers k such that the trimmed 0-based partial alternating sums of the k-th composition in standard order are all distinct.
 * @author Gregory Morse
 */
public class A392709 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A392709() {
    super(1, p -> p.length > 0 && CompositionFirstSums.distinctSums(p, false));
  }
}
