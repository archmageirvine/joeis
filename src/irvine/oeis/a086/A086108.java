package irvine.oeis.a086;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086108 Numbers n with the following property: Every symmetric polynomial of the digits of n is prime. (A symmetric polynomial is unchanged by any permutation of its variables, so the symmetric polynomials of {a,b,c} would be a+b+c,ab+bc+ac and abc.).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A086108 extends FiniteSequence {

  protected A086108(final boolean primesOnly) {
    super(1, FINITE, new Z[0]);
    // A prime product forces a single prime digit p and r ones.
    // For r >= 3, e2 = r*(2*p + r - 1)/2 is composite.
    final Fast primes = new Fast();
    for (int n = 1; n < 1000; ++n) {
      final int a = n % 10;
      final int b = n / 10 % 10;
      final int c = n / 100;
      if (primes.isPrime(a + b + c)
        && (n < 10 || primes.isPrime(a * b + b * c + c * a))
        && (n < 100 || primes.isPrime(a * b * c))
        && (!primesOnly || primes.isPrime(n))) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A086108() {
    this(false);
  }
}
