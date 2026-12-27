package irvine.oeis.a090;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A090332 Numbers with no divisors &gt;1 that are prefixes of other divisors in binary representation.
 * @author Gregory Morse
 */
public class A090332 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A090332() {
    super(1, 1, n -> DivisorDigitFunctions.prefixCount(n, false) == 0);
  }
}
