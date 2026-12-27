package irvine.oeis.a320;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A320725 Prime numbers such that all other numbers obtained from all permutations of all subsets of the digits are nonprime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A320725 extends FiniteSequence {

  protected A320725(final boolean primes) {
    super(1, FINITE, new int[0]);
    // Five or more digits are impossible. A prime avoids 2,3,5,7 and ends
    // in 1 or 9. Ending in 1, avoid 11,41,61,19,881: only zeros and at
    // most one 8 remain. With 8 the number is divisible by 3, else it
    // contains 101. Ending in 9, avoid 19,89: some 4 is required modulo
    // 3. Avoiding 409,449,499 then leaves only sixes, hence a subset 6469.
    // A composite avoids 4,6,8,9 and cannot end any two-digit subset
    // with 0,2,5. The remaining digits 1,3,7 must avoid 111,33,77.
    final Fast prime = new Fast();
    for (long n = 2; n < 10000; ++n) {
      if (prime.isPrime(n) == primes && is(n, primes, prime)) {
        add(Z.valueOf(n));
      }
    }
  }

  private static boolean is(final long n, final boolean primes, final Fast prime) {
    // Every ordered subset is a prefix of some permutation.
    final Permutation perm = Permutation.permuter(n);
    int[] digits;
    while ((digits = perm.next()) != null) {
      long k = 0;
      for (final int digit : digits) {
        k = 10 * k + digit;
        if (k > 1 && k != n && prime.isPrime(k) == primes) {
          return false;
        }
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A320725() {
    this(true);
  }
}
