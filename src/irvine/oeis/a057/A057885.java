package irvine.oeis.a057;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A057885 Numbers n such that digits of n and the prime factorization of n are distinct and nonrepeating.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A057885 extends FiniteSequence {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mTerms = new TreeSet<>();

  private void search(final long n, final long last, final int used, final boolean pandigital) {
    for (long p = mPrime.nextPrime(last); ; p = mPrime.nextPrime(p)) {
      final int digits = Functions.DIGIT_LENGTH.i(p);
      final int total = Integer.bitCount(used) + digits;
      if (total + Functions.DIGIT_LENGTH.i(n * p) > 10) {
        return;
      }
      final int mask = used | Functions.SYNDROME.i(p);
      if (Integer.bitCount(mask) == total) {
        // Counting multiplicities forbids repeated factors. When only
        // distinct prime factors are considered, allow every exponent.
        for (long t = n * p; total + Functions.DIGIT_LENGTH.i(t) <= 10; t *= p) {
          final int len = total + Functions.DIGIT_LENGTH.i(t);
          if ((!pandigital || len == 10) && Integer.bitCount(mask | Functions.SYNDROME.i(t)) == len) {
            mTerms.add(t);
          }
          search(t, p, mask, pandigital);
          if (!pandigital) {
            break;
          }
        }
      }
    }
  }

  /**
   * Construct the sequence.
   * @param pandigital require all digits, ignoring prime exponents
   */
  protected A057885(final boolean pandigital) {
    super(1, FINITE, new Z[0]);
    search(1, 1, 0, pandigital);
    for (final long n : mTerms) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A057885() {
    this(false);
  }
}
