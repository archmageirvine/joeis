package irvine.oeis.a375;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A375125 Strictly increasing run-leader transformation for standard compositions.
 * @author Gregory Morse
 */
public class A375125 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A375125() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runLeaders(p, CompositionParts.RunType.INCREASING)));
  }
}
