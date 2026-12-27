package irvine.oeis.a209;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A209064 Numbers k whose divisors, when expressed in binary, have lengths 1 to tau(k).
 * @author Gregory Morse
 */
public class A209064 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A209064() {
    super(1, 1, n -> DivisorDigitFunctions.consecutiveWidths(n));
  }
}
