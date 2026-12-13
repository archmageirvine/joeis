package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374759 Numbers k such that the leaders of strictly decreasing runs in the k-th composition in standard order are identical.
 * @author Gregory Morse
 */
public class A374759 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374759() {
    super(1, p -> CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.DECREASING)));
  }
}
