package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374767 Numbers k such that the leaders of strictly decreasing runs in the k-th composition in standard order are distinct.
 * @author Gregory Morse
 */
public class A374767 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374767() {
    super(1, p -> CompositionParts.allDistinct(CompositionParts.runLeaders(p, RunType.DECREASING)));
  }
}
