package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374519
 * @author Gregory Morse
 */
public class A374519 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374519() {
    super(1, p -> CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.UNEQUAL)));
  }
}
