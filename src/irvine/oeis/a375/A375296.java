package irvine.oeis.a375;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A375296 Numbers k such that the leaders of maximal weakly increasing runs in the reverse of the k-th composition in standard order (row k of A228351) are not strictly decreasing.
 * @author Gregory Morse
 */
public class A375296 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A375296() {
    super(1, p -> !CompositionParts.decreasing(CompositionParts.runLeaders(CompositionParts.reverse(p), RunType.NONDECREASING), true));
  }
}
