package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374685 Numbers k such that the leaders of strictly increasing runs in the k-th composition in standard order are identical.
 * @author Gregory Morse
 */
public class A374685 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374685() {
    super(1, p -> CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.INCREASING)));
  }
}
