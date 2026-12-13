package irvine.oeis.a355;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A355748 Number of ways to choose a sequence of divisors, one of each part of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A355748 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A355748() {
    super(0, 0, p -> CompositionParts.divisorChoices(p, false));
  }
}
