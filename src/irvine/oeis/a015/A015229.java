package irvine.oeis.a015;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A015229 Theta series of lattice Kappa_11.
 * @author Gregory Morse
 */
public class A015229 extends Sequence0 {

  // Coxeter-Todd construction: six blocks x^2+xy+y^2, with their parity
  // pairs forming a hexacode word. Work in doubled exponents throughout.
  private static final PolynomialRing<Z> R = new PolynomialRing<>(IntegerField.SINGLETON);
  private final boolean mExtend;
  private int mN = -2;
  private int mLimit = -1;
  private Polynomial<Z> mTheta;

  /**
   * Construct the section or extension of the Coxeter-Todd lattice.
   * @param extend true for Kappa_13, false for Kappa_11
   */
  protected A015229(final boolean extend) {
    mExtend = extend;
  }

  /** Construct the sequence. */
  public A015229() {
    this(false);
  }

  // The three nonzero parity pairs give the same series by rotation.
  private Polynomial<Z> block(final int parity, final int h) {
    final long[] counts = new long[mLimit + 1];
    // x^2+xy+y^2+2hx+2h^2 >= max(x^2,y^2)/4.
    final int r = (int) Math.ceil(Math.sqrt(mLimit));
    for (long x = -2L * r - parity; x <= 2L * r + 1; x += 2) {
      for (long y = -2L * r; y <= 2L * r; y += 2) {
        final long n = x * x + x * y + y * y + 2 * h * (x + h);
        if (n <= mLimit) {
          ++counts[(int) n];
        }
      }
    }
    return Polynomial.create(counts);
  }

  private Polynomial<Z> pow(final Polynomial<Z> a, final int n) {
    return R.pow(a, n, mLimit);
  }

  private Polynomial<Z> mul(final Polynomial<Z> a, final Polynomial<Z> b) {
    return R.multiply(a, b, mLimit);
  }

  // Kappa_11: restrict the first block to x=0. For a fixed zero (nonzero)
  // first symbol the remaining weights are 0,4 (3,5) with counts 1,15 (10,6).
  private Polynomial<Z> section(final Polynomial<Z> a, final Polynomial<Z> b) {
    final Polynomial<Z> even = R.add(pow(a, 5), R.multiply(mul(a, pow(b, 4)), Z.valueOf(15)));
    final Polynomial<Z> odd = R.add(R.multiply(mul(pow(a, 2), pow(b, 3)), Z.TEN), R.multiply(pow(b, 5), Z.SIX));
    Polynomial<Z> res = R.zero();
    for (int y = 0; y * (long) y <= mLimit; ++y) {
      final Polynomial<Z> t = (y & 1) == 0 ? even : odd;
      res = R.add(res, (y == 0 ? t : R.multiply(t, Z.TWO)).shift(y * y));
    }
    return res;
  }

  // Kappa_13: add 2h(x_1+x_2)+4h^2. The split weight enumerator of the
  // hexacode distinguishes the first two blocks from the remaining four.
  private Polynomial<Z> glue(final Polynomial<Z> a, final Polynomial<Z> b, final Polynomial<Z> c, final Polynomial<Z> d) {
    final Polynomial<Z> x = mul(pow(c, 2), R.add(pow(a, 4), R.multiply(pow(b, 4), Z.THREE)));
    final Polynomial<Z> y = mul(mul(c, d), mul(a, pow(b, 3)));
    final Polynomial<Z> z = mul(pow(d, 2), R.add(mul(pow(a, 2), pow(b, 2)), pow(b, 4)));
    return R.add(x, R.add(R.multiply(y, Z.valueOf(24)), R.multiply(z, Z.valueOf(18))));
  }

  private Polynomial<Z> extension(final Polynomial<Z> a, final Polynomial<Z> b) {
    final Polynomial<Z> plain = glue(a, b, a, b);
    final Polynomial<Z> shifted = glue(a, b, block(0, 1), block(1, 1));
    // Completing squares translates (x,y) by (4,-2) when h changes by 3.
    Polynomial<Z> res = R.zero();
    for (long h = 0; 4 * h * h <= 3L * mLimit; ++h) {
      final Polynomial<Z> t = h % 3 == 0 ? plain : shifted;
      res = R.add(res, (h == 0 ? t : R.multiply(t, Z.TWO)).shift((int) (4 * (h * h / 3))));
    }
    return res;
  }

  @Override
  public Z next() {
    mN += 2;
    if (mN > mLimit) {
      mLimit = Math.max(16, 2 * mN);
      final Polynomial<Z> a = block(0, 0);
      final Polynomial<Z> b = block(1, 0);
      mTheta = mExtend ? extension(a, b) : section(a, b);
    }
    return mTheta.coeff(mN);
  }
}
