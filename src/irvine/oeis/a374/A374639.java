package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374639 Numbers k such that the leaders of maximal anti-runs in the k-th composition in standard order (A066099) are not distinct.
 * @author Gregory Morse
 */
public class A374639 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374639() {
    super(1, p -> !CompositionParts.allDistinct(CompositionParts.runLeaders(p, RunType.UNEQUAL)));
  }
}
