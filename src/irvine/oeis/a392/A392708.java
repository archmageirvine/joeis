package irvine.oeis.a392;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A392708 Numbers k such that the 0-based partial alternating sums of the k-th composition in standard order are all distinct.
 * @author Gregory Morse
 */
public class A392708 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A392708() {
    super(1, p -> CompositionFirstSums.distinctSums(p, true));
  }
}
