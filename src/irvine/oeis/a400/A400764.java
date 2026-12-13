package irvine.oeis.a400;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A400764 Numbers k &gt; 0 such that the k-th composition in standard order has the same first and last parts.
 * @author Gregory Morse
 */
public class A400764 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A400764() {
    super(1, p -> p.length > 0 && p[0] == CompositionParts.last(p));
  }
}
