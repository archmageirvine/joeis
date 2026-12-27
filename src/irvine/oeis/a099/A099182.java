package irvine.oeis.a099;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.DigitSetMinimum;

/**
 * A099182 a[n] is the smallest prime built up using the sets of digits {0,1},{0,1,2},...,{0,1,2,3,4,5,6,7,8,9}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A099182 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param emirp require a different prime on reversal
   */
  protected A099182(final int offset, final boolean emirp) {
    super(offset, FINITE, new Z[0]);
    final Fast primes = new Fast();
    for (int k = 2; k <= 10; ++k) {
      add(Z.valueOf(DigitSetMinimum.least((1 << k) - 1, true, n -> primes.isPrime(n) && (!emirp || (n != Functions.REVERSE.l(n) && primes.isPrime(Functions.REVERSE.l(n)))))));
    }
  }

  /** Construct the sequence. */
  public A099182() {
    this(2, false);
  }
}
