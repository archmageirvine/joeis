package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374701
 * @author Gregory Morse
 */
public class A374701 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374701() {
    super(1, p -> CompositionParts.allDistinct(CompositionParts.runLeaders(p, RunType.NONINCREASING)));
  }
}
