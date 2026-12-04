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
    super(0, A276076::compute);
  }

  private static Z compute(final long n) {
    long m = n;
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z result = Z.ONE;
    for (long radix = 2; m > 0; ++radix) {
      result = result.multiply(p.pow(m % radix));
      m /= radix;
      p = prime.nextPrime(p);
    }
    return result;
  }
}
