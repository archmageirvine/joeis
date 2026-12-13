package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374744
 * @author Gregory Morse
 */
public class A374744 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374744() {
    super(1, p -> CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.NONINCREASING)));
  }
}
