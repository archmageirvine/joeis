package irvine.oeis.a133;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.DigitSetMinimum;

/**
 * A133191 Smallest prime containing all digits except n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A133191 extends FiniteSequence {

  protected A133191(final boolean emirp) {
    super(0, FINITE, new Z[0]);
    final Fast primes = new Fast();
    for (int k = 0; k < 10; ++k) {
      // Nine distinct digits preclude a palindrome at these lengths.
      add(Z.valueOf(DigitSetMinimum.least(1023 ^ (1 << k), true, n -> primes.isPrime(n) && (!emirp || primes.isPrime(Functions.REVERSE.l(n))))));
    }
  }

  /** Construct the sequence. */
  public A133191() {
    this(false);
  }
}
