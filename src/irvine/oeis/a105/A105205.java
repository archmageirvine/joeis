package irvine.oeis.a105;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.LambdaSequence;

/**
 * A105205 Number of compositions of n such that the greatest part occurs with odd multiplicity.
 * @author Gregory Morse
 */
public class A105205 extends LambdaSequence {

  /** Construct the sequence. */
  public A105205() {
    super(1, CompositionPartExtremes.parityFilter(false, false));
  }
}
