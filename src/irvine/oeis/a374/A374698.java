package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374698 Numbers k such that the leaders of strictly increasing runs in the k-th composition in standard order are distinct.
 * @author Gregory Morse
 */
public class A374698 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374698() {
    super(1, p -> CompositionParts.allDistinct(CompositionParts.runLeaders(p, RunType.INCREASING)));
  }
}
