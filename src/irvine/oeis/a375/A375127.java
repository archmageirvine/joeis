package irvine.oeis.a375;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A375127 The anti-run-leader transformation for standard compositions.
 * @author Gregory Morse
 */
public class A375127 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A375127() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runLeaders(p, CompositionParts.RunType.UNEQUAL)));
  }
}
