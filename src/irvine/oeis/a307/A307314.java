package irvine.oeis.a307;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A307314 Number of divisors d of 2n such that adding d to 2n in binary requires no carries.
 * @author Gregory Morse
 */
public class A307314 extends LambdaSequence {

  /** Construct the sequence. */
  public A307314() {
    super(1, n -> DivisorDigitFunctions.disjointBits(n, 0));
  }
}
