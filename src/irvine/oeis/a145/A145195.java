package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A145195 Odd composite numbers n with property that at least one prime divisor p of n is a substring of the binary representation of n.
 * @author Gregory Morse
 */
public class A145195 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A145195() {
    super(1, 1, n -> (n & 1) != 0 && !Z.valueOf(n).isProbablePrime() && DivisorDigitFunctions.primeSubstringCount(n) > 0);
  }
}
