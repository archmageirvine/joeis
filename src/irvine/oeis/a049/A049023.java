package irvine.oeis.a049;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.FactoredNeighborPrimality;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A049023 Smaller of amicable pairs of Euler's first form with GCD a power of 2.
 * @author Gregory Morse
 */
public class A049023 extends AbstractSequence {

  private final boolean mExtraPrime;
  private final boolean mLarger;
  private final TreeMap<Z, Z> mPairs = new TreeMap<>();
  private int mN = 0;

  protected A049023(final int offset, final boolean extraPrime, final boolean larger) {
    super(offset);
    mExtraPrime = extraPrime;
    mLarger = larger;
  }

  /** Construct the sequence. */
  public A049023() {
    this(0, false, false);
  }

  private boolean prime(final Z n) {
    if (n.bitLength() <= 61 || n.isEven()) {
      return n.isPrime();
    }
    final Z divisor = Z.ONE.shiftLeft(n.add(1).getLowestSetBit());
    return new FactoredNeighborPrimality(divisor, 2).isPrime(n, false);
  }

  // With g the gcd and d = 2g - sigma(g), Euler's first form
  // g(u-1)(v-1), g(uv-1) requires (du-g)(dv-g) = g^2.
  private void check(final Z g, final Z d, final Z f) {
    final Z[] u = g.add(f).divideAndRemainder(d);
    if (u[1].isZero()) {
      final Z p = u[0].subtract(1);
      if (prime(p) && !g.mod(p).isZero()) {
        final Z[] v = g.add(g.square().divide(f)).divideAndRemainder(d);
        if (v[1].isZero()) {
          final Z q = v[0].subtract(1);
          final Z r = u[0].multiply(v[0]).subtract(1);
          if (prime(q) && prime(r) && !g.mod(q).isZero() && !g.mod(r).isZero()) {
            mPairs.put(g.multiply(p).multiply(q), g.multiply(r));
          }
        }
      }
    }
  }

  private void search(final int n) {
    final Z a = Z.ONE.shiftLeft(n);
    if (mExtraPrime) {
      // For g = a*l with l prime, d = l - (2a-1) > 0. The smaller
      // factor f of g^2 is either 2^k or l*2^k since l > a.
      // Substitute l = d + 2a - 1 in the condition d | g + f.
      final Z m = a.multiply2().subtract(1);
      for (int k = 0; k <= 2 * n; ++k) {
        final Z f = Z.ONE.shiftLeft(k);
        for (final Z d : Jaguar.factor(a.multiply(m).add(f)).divisors()) {
          final Z l = d.add(m);
          if (prime(l)) {
            check(a.multiply(l), d, f);
          }
        }
        if (k < n) {
          for (final Z d : Jaguar.factor(a.add(f)).divisors()) {
            final Z l = d.add(m);
            if (prime(l)) {
              check(a.multiply(l), d, f.multiply(l));
            }
          }
        }
      }
    } else {
      for (int k = 0; k < n; ++k) {
        check(a, Z.ONE, Z.ONE.shiftLeft(k));
      }
    }
  }

  @Override
  public Z next() {
    // The prime-times-power family is ordered by exponent first.
    // In the pure-power case both primes exceed or equal 2^n.
    while (mPairs.isEmpty() || (!mExtraPrime && mPairs.firstKey().compareTo(Z.ONE.shiftLeft(3L * (mN + 1))) >= 0)) {
      search(++mN);
    }
    final Map.Entry<Z, Z> pair = mPairs.pollFirstEntry();
    return mLarger ? pair.getValue() : pair.getKey();
  }
}
