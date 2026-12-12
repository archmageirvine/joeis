package irvine.oeis.a355;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A355748
 * @author Gregory Morse
 */
public class A355748 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A355748() {
    super(0, 0, p -> CompositionParts.divisorChoices(p, false));
  }
}
