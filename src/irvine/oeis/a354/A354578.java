package irvine.oeis.a354;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A354578
 * @author Gregory Morse
 */
public class A354578 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A354578() {
    super(0, 0, p -> CompositionParts.divisorChoices(p, true));
  }
}
