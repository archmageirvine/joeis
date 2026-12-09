package irvine.oeis.a125;

import java.util.ArrayList;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.Sequence0;

/**
 * A125810 Triangle of q-Bell number coefficients, read by rows that form polynomials in q, giving the eigensequence for the triangle of q-binomial coefficients.
 * for the triangle of q-binomial coefficients.
 * @author Gregory Morse
 */
public class A125810 extends Sequence0 {

  /** Construct the sequence. */
  public A125810() {
    super();
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final ArrayList<Polynomial<Z>> mBell = new ArrayList<>();
  private Polynomial<Z> mRow = RING.one();
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mRow.degree()) {
      mBell.add(mRow);
      mRow = RING.zero();
      final int n = mBell.size() - 1;
      for (int k = 0; k <= n; ++k) {
        final Polynomial<Z> binomial = Polynomial.create(GaussianBinomialPolynomials.polynomial(n, k, k * (n - k)));
        mRow = RING.add(mRow, RING.multiply(mBell.get(k), binomial));
      }
      mK = 0;
    }
    return mRow.coeff(mK);
  }
}
