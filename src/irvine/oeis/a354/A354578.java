package irvine.oeis.a354;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A354578 Number of ways to choose a divisor of each part of the n-th composition in standard order such that no adjacent divisors are equal.
 * @author Gregory Morse
 */
public class A354578 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A354578() {
    super(0, 0, p -> CompositionParts.divisorChoices(p, true));
  }
}
