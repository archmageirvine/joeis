package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374638
 * @author Gregory Morse
 */
public class A374638 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374638() {
    super(1, p -> CompositionParts.allDistinct(CompositionParts.runLeaders(p, RunType.UNEQUAL)));
  }
}
