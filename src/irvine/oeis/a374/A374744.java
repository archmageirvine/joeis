package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374744 Numbers k such that the leaders of weakly decreasing runs in the k-th composition in standard order (A066099) are identical.
 * @author Gregory Morse
 */
public class A374744 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374744() {
    super(1, p -> CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.NONINCREASING)));
  }
}
