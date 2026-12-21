package irvine.oeis.a374;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence1;

/**
 * A374032 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278226(A374031(i)) = A278226(A374031(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A374032 extends Sequence1 {

  private final Map<List<Z>, Z> mLabels = new HashMap<>();
  // Evaluate A328768 with integer coefficients, cancelling p before multiplication.
  static class Derivative extends LambdaSequence {
    Derivative() {
      super(2, n -> {
        final FactorSequence fs = Jaguar.factor(n);
        Z sum = Z.ZERO;
        for (final Z p : fs.toZArray()) {
          final Z base = Functions.PRIMORIAL_COUNT.z(Functions.PRIME_PI.l(p) - 1);
          sum = sum.add(base.multiply(n / p.longValueExact()).multiply(fs.getExponent(p)));
        }
        return sum;
      });
    }
  }

  private static final DirectSequence DERIVATIVE = new Derivative();
  private final Fast mPrime = new Fast();
  private final DirectSequence mSource;
  private long mN = 0;

  // Euclidean reduction avoids long chains of binary subtractions on primorials.
  static Z gcd(final Z x, final Z y) {
    Z a = x;
    Z b = y;
    while (!b.isZero()) {
      final Z r = a.mod(b);
      a = b;
      b = r;
    }
    return a;
  }

  /**
   * Construct the transform for a source taking primorial values at primes.
   * @param source nonnegative input terms
   */
  protected A374032(final DirectSequence source) {
    mSource = source;
  }

  /** Construct the sequence. */
  public A374032() {
    this(new LambdaSequence(1, n -> n == 1 ? Z.ZERO : gcd(Functions.PRIMORIAL_BASE_LOG.z(n), DERIVATIVE.a(n))));
  }

  @Override
  public Z next() {
    // At primes both A374031 and A373985 have just one nonzero digit, 1.
    final List<Z> digits = new ArrayList<>();
    if (mPrime.isPrime(++mN)) {
      digits.add(Z.ONE);
    } else {
      for (final Z d : PrimorialBase.primorialBaseList(mSource.a(mN))) {
        if (!d.isZero()) {
          digits.add(d);
        }
      }
      Collections.sort(digits);
    }
    return mLabels.computeIfAbsent(digits, k -> Z.valueOf(mLabels.size() + 1));
  }
}
