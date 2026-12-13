package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A374520
 * @author Gregory Morse
 */
public class A374520 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374520() {
    super(1, p -> !CompositionParts.allEqual(CompositionParts.runLeaders(p, RunType.UNEQUAL)));
  }
}
