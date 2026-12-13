package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374633 Numbers k such that the leaders of weakly increasing runs in the k-th composition in standard order (A066099) are identical.
 * @author Gregory Morse
 */
public class A374633 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374633() {
    super(1, p -> CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.NONDECREASING)));
  }
}
