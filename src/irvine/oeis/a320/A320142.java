package irvine.oeis.a320;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A320142 Numbers that have exactly two middle divisors.
 * @author Gregory Morse
 */
public class A320142 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A320142() {
    super(1, 1, n -> DivisorDigitFunctions.middle(n, 0).size() == 2);
  }
}
