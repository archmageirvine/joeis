package irvine.oeis.a375;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A375295
 * @author Gregory Morse
 */
public class A375295 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A375295() {
    super(1, p -> !CompositionParts.decreasing(CompositionParts.runLeaders(p, RunType.NONDECREASING), true));
  }
}
