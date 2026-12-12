package irvine.oeis.a105;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.LambdaSequence;

/**
 * A105201 Number of compositions of n such that the least part occurs with even multiplicity.
 * @author Gregory Morse
 */
public class A105201 extends LambdaSequence {

  /** Construct the sequence. */
  public A105201() {
    super(1, CompositionPartExtremes.parityFilter(true, true));
  }
}
