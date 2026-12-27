package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A090329 Number of divisors of n that are prefixes of other divisors of n in binary representation.
 * @author Gregory Morse
 */
public class A090329 extends LambdaSequence {

  /** Construct the sequence. */
  public A090329() {
    super(1, n -> Z.valueOf(DivisorDigitFunctions.prefixCount(n, true)));
  }
}
