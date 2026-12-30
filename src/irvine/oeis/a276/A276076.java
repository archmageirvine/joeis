package irvine.oeis.a276;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A276076 Factorial base exp-function: digits in factorial base representation of n become the exponents of successive prime factors whose product a(n) is.
 * @author Gregory Morse
 */
public class A276076 extends LambdaSequence {

  /** Construct the sequence. */
  public A276076() {
    super(0, n -> compute(Z.valueOf(n)));
  }

  @Override
  public Z a(final Z n) {
    return compute(n);
  }

  private static Z compute(final Z n) {
    Z m = n;
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z result = Z.ONE;
    for (long radix = 2; m.signum() > 0; ++radix) {
      result = result.multiply(p.pow(m.mod(radix)));
      m = m.divide(radix);
      p = prime.nextPrime(p);
    }
    return result;
  }
}
