package irvine.oeis.a375;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A375295 Numbers k such that the leaders of maximal weakly increasing runs in the k-th composition in standard order (row k of A066099) are not strictly decreasing.
 * @author Gregory Morse
 */
public class A375295 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A375295() {
    super(1, p -> !CompositionParts.decreasing(CompositionParts.runLeaders(p, RunType.NONDECREASING), true));
  }
}
