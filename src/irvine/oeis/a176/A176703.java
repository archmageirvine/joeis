package irvine.oeis.a176;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A176703 Coefficients of a recursive polynomial based on Chaitin's S expressions: a(0)=1; a(1)=x; a(2)=1; a(n)=vector(a(n-1)).reverse(a(n-1)).
 * @author Gregory Morse
 */
public class A176703 extends Sequence0 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private int mN = 0;
  private int mK = -1;

  {
    mRows.add(RING.one());
    mRows.add(RING.x());
    mRows.add(RING.one());
  }

  @Override
  public Z next() {
    if (++mK > (mN + 1) / 2) {
      ++mN;
      mK = 0;
      if (mN == mRows.size()) {
        Polynomial<Z> row = RING.zero();
        for (int j = 0; j < mN; ++j) {
          row = RING.add(row, RING.multiply(mRows.get(j), mRows.get(mN - 1 - j)));
        }
        mRows.add(row);
      }
    }
    final Polynomial<Z> row = mRows.get(mN);
    return mK > row.degree() ? Z.ZERO : row.coeff(mK);
  }
}
