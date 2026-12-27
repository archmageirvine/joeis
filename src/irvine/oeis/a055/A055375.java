package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.Sequence;
import irvine.oeis.a007.A007318;

/**
 * A055375 Euler transform of Pascal's triangle A007318.
 * @author Sean A. Irvine
 */
public class A055375 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final ArrayList<Polynomial<Z>> mInput = new ArrayList<>();
  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  private Sequence mSource;
  private int mN = -1;
  private int mM = -1;

  protected Sequence getUnderlyingSequence() {
    return new A007318().skip(1);
  }

  // Coefficient recurrence from the logarithmic derivative of the bivariate Euler product.
  static Polynomial<Z> eulerRow(final ArrayList<Polynomial<Z>> input, final ArrayList<Polynomial<Z>> rows, final boolean distinct) {
    final int n = rows.size();
    if (n == 0) {
      return RING.one();
    }
    Polynomial<Z> sum = RING.zero();
    for (int k = 1; k <= n; ++k) {
      final Polynomial<Z> t = RING.multiply(input.get(k - 1), Z.valueOf(k));
      for (int d = 1; d * k <= n; ++d) {
        final Polynomial<Z> p = RING.multiply(t.substitutePower(d), rows.get(n - d * k));
        sum = RING.signedAdd(!distinct || (d & 1) == 1, sum, p);
      }
    }
    final Polynomial<Z> res = RING.empty();
    for (final Z c : sum) {
      res.add(c.divide(n));
    }
    return res;
  }

  static Polynomial<Z> readRow(final Sequence seq, final int n, final int first) {
    final Polynomial<Z> row = RING.empty();
    for (int k = 0; k <= n; ++k) {
      row.add(k < first ? Z.ZERO : seq.next());
    }
    return row;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      if (++mN == 0) {
        mSource = getUnderlyingSequence();
      } else {
        mInput.add(readRow(mSource, mN, 0));
      }
      mRows.add(eulerRow(mInput, mRows, false));
      mM = 0;
    }
    return mRows.get(mN).coeff(mM);
  }
}
