package irvine.oeis.a392;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A392712 Numbers k such that the trimmed partial alternating sums of the k-th composition in standard order are all equal.
 * @author Gregory Morse
 */
public class A392712 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A392712() {
    super(1, p -> CompositionParts.allEqual(CompositionFirstSums.alternating(p, false, false)));
  }
}
