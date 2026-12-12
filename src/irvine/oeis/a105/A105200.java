package irvine.oeis.a105;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.LambdaSequence;

/**
 * A105200 Number of compositions of n such that the least part occurs with odd multiplicity.
 * @author Gregory Morse
 */
public class A105200 extends LambdaSequence {

  /** Construct the sequence. */
  public A105200() {
    super(1, CompositionPartExtremes.parityFilter(true, false));
  }
}
