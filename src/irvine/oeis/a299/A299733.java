package irvine.oeis.a299;

import java.util.HashSet;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.polynomial.CyclotomicPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A299733 Prime numbers represented in more than one way by cyclotomic binary forms f(x,y) with x and y prime numbers and y &lt; x.
 * @author Georg Fischer
 */
public class A299733 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mA = new TreeSet<>();
  private Z mLimit = Z.ONE;

  private Z form(final Polynomial<Z> p, final long x, final long y) {
    Z v = Z.ONE;
    Z t = Z.ONE;
    for (int i = p.degree() - 1; i >= 0; --i) {
      t = t.multiply(y);
      v = v.multiply(x).add(t.multiply(p.coeff(i)));
    }
    return v;
  }

  @Override
  public Z next() {
    while (mA.isEmpty()) {
      final Z lo = mLimit;
      mLimit = mLimit.shiftLeft(4);
      final HashSet<Z> seen = new HashSet<>();
      // Pairing conjugate roots gives lower bounds (x-y)^d and
      // (xy)^(d/2) * Phi_k(1), with d = phi(k) >= sqrt(k/2).
      final long bits = mLimit.bitLength();
      for (long k = 3; k <= 2 * bits * bits; ++k) {
        final long d = Functions.PHI.l(k);
        if (d >= bits) {
          continue;
        }
        final long bound = mLimit.root(d).longValueExact();
        final Z product = mLimit.root(d / 2);
        final Polynomial<Z> p = CyclotomicPolynomials.cyclotomic(k);
        for (long y = 2; y <= bound; y = mPrime.nextPrime(y)) {
          for (long x = mPrime.nextPrime(y); x - y <= bound && Z.valueOf(x).multiply(y).compareTo(product) <= 0; x = mPrime.nextPrime(x)) {
            final Z v = form(p, x, y);
            if (v.compareTo(lo) > 0 && v.compareTo(mLimit) <= 0 && !seen.add(v) && v.isProbablePrime()) {
              mA.add(v);
            }
          }
        }
      }
    }
    return mA.pollFirst();
  }
}
