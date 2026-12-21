package irvine.oeis.a286;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.prime.Puma;
import irvine.math.MemoryFunction1;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a019.A019565;
import irvine.oeis.a065.A065642;

/**
 * A286543 Restricted growth sequence of A286542.
 * @author Gregory Morse
 */
public class A286543 extends Sequence0 {

  private final boolean mSignature;
  private final Map<List<Z>, Z> mLabels = new HashMap<>();
  private int mN = -1;

  private final MemoryFunction1<Z> mValues = new MemoryFunction1<>() {
    private final A019565 mRadical = new A019565();

    @Override
    protected Z compute(final int n) {
      if (n < 2) {
        return Z.valueOf(n + 1);
      }
      final Z mask = support(n);
      final int steps = steps(n);
      return mRadical.a(mask).multiply(multiplier(mask, steps));
    }
  };

  /**
   * Construct the transform.
   * @param signature use the prime signature rather than the binary exponent sum
   */
  protected A286543(final boolean signature) {
    mSignature = signature;
  }

  /** Construct the sequence. */
  public A286543() {
    this(true);
  }

  // Strip trailing ones (successors with unchanged support), then the
  // zero which applied A019565. The all-ones case starts at A285332(1).
  private Z support(final int n) {
    final int t = n >>> Integer.numberOfTrailingZeros(~n);
    return t == 0 ? Z.ONE : mValues.get(t / 2);
  }

  private int steps(final int n) {
    final int k = Integer.numberOfTrailingZeros(~n);
    return (n >>> k) == 0 ? k - 1 : k;
  }

  private Z multiplier(final Z mask, final int steps) {
    // The first k nonunit smooth products use only the first k primes
    // of the support: each of those primes already precedes any later one.
    final Z[] primes = new Z[Math.min(steps, mask.bitCount())];
    Z radical = Z.ONE;
    for (int i = 0, j = 0; i < primes.length; ++j) {
      if (mask.testBit(j)) {
        primes[i] = Puma.primeZ(j + 1L);
        radical = radical.multiply(primes[i++]);
      }
    }
    Z value = radical;
    for (int i = 0; i < steps; ++i) {
      value = A065642.successor(value, primes);
    }
    return value.divide(radical);
  }

  @Override
  public Z next() {
    ++mN;
    final Z mask = mN == 0 ? Z.ZERO : support(mN);
    Z extra = mN == 0 ? Z.ONE : multiplier(mask, steps(mN));
    Z sum = mask;
    final List<Z> key = new ArrayList<>();
    for (int j = 0; !extra.isOne(); ++j) {
      if (mask.testBit(j)) {
        final Z p = Puma.primeZ(j + 1L);
        int e = 0;
        while (extra.mod(p).isZero()) {
          extra = extra.divide(p);
          ++e;
        }
        if (e > 0) {
          if (mSignature) {
            key.add(Z.valueOf(e));
          } else {
            sum = sum.add(Z.valueOf(e).shiftLeft(j));
          }
        }
      }
    }
    // The support size and sorted excesses determine the prime signature.
    Collections.sort(key);
    key.add(mSignature ? Z.valueOf(mask.bitCount()) : sum);
    return mLabels.computeIfAbsent(key, k -> Z.valueOf(mLabels.size() + 1));
  }
}
