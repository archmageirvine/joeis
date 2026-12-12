package irvine.oeis.a105;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.LambdaSequence;

/**
 * A105204 Number of compositions of n such that the greatest part occurs with even multiplicity.
 * @author Gregory Morse
 */
public class A105204 extends LambdaSequence {

  /** Construct the sequence. */
  public A105204() {
    super(1, CompositionPartExtremes.parityFilter(false, true));
  }
}
