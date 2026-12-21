package irvine.oeis.a375;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A375126 Strictly decreasing run-leader transformation for standard compositions.
 * @author Gregory Morse
 */
public class A375126 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A375126() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runLeaders(p, CompositionParts.RunType.DECREASING)));
  }
}
