package irvine.oeis.a153;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A153746 Numbers k such that there are 8 digits in k^2 and for each factor f of 8 (1,2,4) the sum of digit groupings of size f is a square.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A153746 extends FiniteSequence {

  private static boolean isSolution(final long square, final int digits) {
    long base = 1;
    for (int i = 1; i < digits; ++i) {
      base *= 10;
      if (digits % i == 0 && !Predicates.SQUARE.is(Functions.DIGIT_SUM.l(base, square))) {
        return false;
      }
    }
    return true;
  }

  private static long[] solutions(final int digits) {
    final long b = Z.TEN.pow(digits / 2).longValueExact();
    final long lo = Functions.SQRT.l(b * b / 10) + 1;
    final TreeSet<Long> solutions = new TreeSet<>();
    // If the two halves sum to s^2, then (k-s)(k+s) is divisible by b-1.
    // Split b-1 = d*e and solve k = s (mod d), k = -s (mod e).
    for (final Z divisor : Jaguar.factor(b - 1).divisors()) {
      final long d = divisor.longValueExact();
      final long e = (b - 1) / d;
      final long g = Functions.GCD.l(d, e);
      final long m = e / g;
      final long inv = m == 1 ? 0 : LongUtils.modInverse(d / g, m);
      // g is odd and must divide 2s.
      for (long s = g; s * s <= 2 * (b - 1); s += g) {
        final long start = s + d * Math.floorMod(-2 * (s / g) * inv, m);
        for (long k = start; k < b; k += d * m) {
          if (k >= lo && k * k / b + k * k % b == s * s && isSolution(k * k, digits)) {
            solutions.add(k);
          }
        }
      }
    }
    return solutions.stream().mapToLong(Long::longValue).toArray();
  }

  protected A153746(final int digits) {
    super(1, FINITE, solutions(digits));
  }

  /** Construct the sequence. */
  public A153746() {
    this(8);
  }
}
