package irvine.oeis.a375;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A375123 Weakly increasing run-leader transformation for standard compositions.
 * @author Gregory Morse
 */
public class A375123 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A375123() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runLeaders(p, CompositionParts.RunType.NONDECREASING)));
  }
}
