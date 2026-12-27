package irvine.oeis.a072;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A072885 Primes p with a prime number of digits in all base b with 1 &lt;= b &lt;= p.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A072885 extends FiniteSequence {

  /** Construct the sequence. */
  public A072885() {
    super(1, FINITE, new Z[0]);
    // For p >= 27 and b = floor(cuberoot(p)), b^3 <= p < (b+1)^3 <= b^4.
    final Fast prime = new Fast();
    for (long p = 2; p < 27; p = prime.nextPrime(p)) {
      int base = 2;
      while (base <= p && prime.isPrime(Functions.DIGIT_LENGTH.i(base, p))) {
        ++base;
      }
      if (base > p) {
        add(Z.valueOf(p));
      }
    }
  }
}
