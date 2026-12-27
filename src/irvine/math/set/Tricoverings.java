package irvine.math.set;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coverings of a labeled set by distinct nonempty blocks, each point in exactly three blocks.
 * @author Gregory Morse
 */
public class Tricoverings {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mX;
  private final List<Polynomial<Z>> mSecond = new ArrayList<>();
  private final List<Polynomial<Z>> mThird = new ArrayList<>();
  private final List<Polynomial<Z>> mMixed = new ArrayList<>();
  private final List<Polynomial<Z>> mPairs = new ArrayList<>();

  /**
   * Construct the counter.
   * @param markBlocks retain the number of blocks instead of evaluating at 1
   */
  public Tricoverings(final boolean markBlocks) {
    mX = markBlocks ? RING.x() : RING.one();
  }

  // Moments of d times a formal Poisson variable of mean mu/d.
  private Polynomial<Z> moment(final List<Polynomial<Z>> values, final int n, final int d, final Polynomial<Z> mu) {
    while (values.size() <= n) {
      final int k = values.size();
      Polynomial<Z> sum = RING.zero();
      Z power = Z.ONE;
      for (int j = k - 1; j >= 0; --j) {
        sum = RING.add(sum, RING.multiply(values.get(j), Binomial.binomial(k - 1, j).multiply(power)));
        power = power.multiply(d);
      }
      values.add(k == 0 ? RING.one() : RING.multiply(sum, mu));
    }
    return values.get(n);
  }

  // Keep the diagonal E[(X(X-1)(X-2))^a X^(k-a)], with X of mean x.
  // Multiplication by X inside the expectation acts as x(1+d/dx);
  // multiplication by its third falling factorial acts as x^3(1+d/dx)^3.
  private void advance() {
    final int k = mMixed.size();
    Polynomial<Z> last = k == 0 ? RING.one() : mMixed.get(k - 1);
    if (k > 0) {
      for (int i = 0; i < 3; ++i) {
        last = RING.add(last, RING.diff(last));
      }
      last = last.shift(3);
      for (int i = 0; i < k; ++i) {
        final Polynomial<Z> p = mMixed.get(i);
        mMixed.set(i, RING.add(p, RING.diff(p)).shift(1));
      }
    }
    mMixed.add(last);
  }

  /**
   * Return the counting polynomial, or its value at 1 as a constant polynomial.
   * @param n number of points
   * @return counts by number of blocks
   */
  public Polynomial<Z> row(final int n) {
    // Extract [z_1^3 ... z_n^3] from the product of (1+x*z_S) over nonempty
    // subsets S. Expanding its logarithm gives E[(binomial(X,3)+X*Y+W)^n]
    // for independent formal Poisson variables of means x, -x^2/2, x^3/3.
    // Scale by 6^n to keep the arithmetic integral.
    final Polynomial<Z> y = RING.multiply(RING.pow(mX, 2), Z.THREE.negate());
    final Polynomial<Z> w = RING.multiply(RING.pow(mX, 3), Z.TWO);
    while (mPairs.size() <= n) {
      final int k = mPairs.size();
      advance();
      Polynomial<Z> sum = RING.zero();
      for (int j = 0; j <= k; ++j) {
        final Polynomial<Z> mixed = mMixed.get(k - j);
        final Polynomial<Z> term = RING.isOne(mX) ? RING.monomial(RING.eval(mixed, Z.ONE), 0) : mixed;
        final Polynomial<Z> prod = RING.multiply(term, moment(mSecond, j, 6, y));
        sum = RING.add(sum, RING.multiply(prod, Binomial.binomial(k, j)));
      }
      mPairs.add(sum);
    }
    Polynomial<Z> total = RING.zero();
    for (int j = 0; j <= n; ++j) {
      final Polynomial<Z> prod = RING.multiply(mPairs.get(n - j), moment(mThird, j, 6, w));
      total = RING.add(total, RING.multiply(prod, Binomial.binomial(n, j)));
    }
    final Polynomial<Z> result = RING.empty();
    final Z denom = Z.SIX.pow(n);
    for (final Z value : total) {
      result.add(value.divide(denom));
    }
    return result;
  }
}
