package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374768 Numbers k such that the leaders of weakly increasing runs in the k-th composition in standard order (A066099) are distinct.
 * @author Gregory Morse
 */
public class A374768 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374768() {
    super(1, p -> CompositionParts.allDistinct(CompositionParts.runLeaders(p, RunType.NONDECREASING)));
  }
}
