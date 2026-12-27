package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A090333 Nonprimes with no divisors &gt;1 that are prefixes of other divisors in binary representation.
 * @author Gregory Morse
 */
public class A090333 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A090333() {
    super(1, 1, n -> !Z.valueOf(n).isProbablePrime() && DivisorDigitFunctions.prefixCount(n, false) == 0);
  }
}
