package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374520 Numbers k such that the leaders of maximal anti-runs in the k-th composition in standard order (A066099) are not identical.
 * @author Gregory Morse
 */
public class A374520 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374520() {
    super(1, p -> !CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.UNEQUAL)));
  }
}
