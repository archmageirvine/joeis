package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A090330 Number of divisors &gt;1 of n that are prefixes of other divisors of n in binary representation.
 * @author Gregory Morse
 */
public class A090330 extends LambdaSequence {

  /** Construct the sequence. */
  public A090330() {
    super(1, n -> Z.valueOf(DivisorDigitFunctions.prefixCount(n, false)));
  }
}
