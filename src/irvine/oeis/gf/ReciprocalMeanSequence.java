package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Iterate the mean of F(x) and 1/F(-x F(x)^k), starting at 1+2x.
 * @author Gregory Morse
 */
public class ReciprocalMeanSequence extends Sequence0 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final int mPower;
  private final boolean mAgm;
  private int mN = -1;
  private int mLimit = 1;
  private Polynomial<Z> mG = Polynomial.create(1, 2);

  /**
   * Construct the sequence.
   * @param power exponent k
   * @param agm use the arithmetic-geometric mean instead of the arithmetic mean
   */
  public ReciprocalMeanSequence(final int power, final boolean agm) {
    mPower = power;
    mAgm = agm;
  }

  // Group terms into blocks to avoid a full series multiplication per coefficient.
  private Polynomial<Z> compose(final Polynomial<Z> f, final Polynomial<Z> x) {
    final int step = (int) Math.sqrt(mLimit);
    final List<Polynomial<Z>> powers = new ArrayList<>();
    powers.add(RING.one());
    for (int i = 1; i <= step; ++i) {
      powers.add(RING.multiply(powers.get(i - 1), x, mLimit));
    }
    Polynomial<Z> sum = RING.zero();
    for (int k = f.degree() / step * step; k >= 0; k -= step) {
      sum = RING.multiply(sum, powers.get(step), mLimit - k);
      for (int j = 0; j < step && k + j <= f.degree(); ++j) {
        sum = RING.add(sum, RING.multiply(powers.get(j).truncate(mLimit - k), f.coeff(k + j)));
      }
    }
    return sum;
  }

  private Z half(final Z v) {
    if (!v.isEven()) {
      throw new ArithmeticException("Nonintegral mean");
    }
    return v.divide2();
  }

  private Polynomial<Z> mean(Polynomial<Z> a, Polynomial<Z> b) {
    while (!a.equals(b)) {
      final Z[] sum = new Z[mLimit + 1];
      for (int i = 0; i <= mLimit; ++i) {
        sum[i] = half(a.coeff(i).add(b.coeff(i)));
      }
      if (!mAgm) {
        return Polynomial.create(sum);
      }
      final Polynomial<Z> product = RING.multiply(a, b, mLimit);
      final Z[] root = new Z[mLimit + 1];
      root[0] = Z.ONE;
      for (int i = 1; i <= mLimit; ++i) {
        Z t = product.coeff(i);
        for (int j = 1; j < i; ++j) {
          t = t.subtract(root[j].multiply(root[i - j]));
        }
        root[i] = half(t);
      }
      a = Polynomial.create(sum);
      b = Polynomial.create(root);
    }
    return a;
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = mN + mN / 3;
      mG = Polynomial.create(1, 2);
      while (true) {
        final Polynomial<Z> x = RING.negate(RING.pow(mG, mPower, mLimit - 1)).shift(1);
        final Polynomial<Z> b = RING.series(RING.one(), compose(mG, x), mLimit);
        if (mG.equals(b)) {
          break;
        }
        mG = mean(mG, b);
      }
    }
    return mG.coeff(mN);
  }
}
