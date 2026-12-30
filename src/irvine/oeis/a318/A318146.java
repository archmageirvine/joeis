package irvine.oeis.a318;

import java.util.ArrayList;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A318146 Coefficients of the Omega polynomials of order 2, triangle T(n,k) read by rows with 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A318146 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mOrder;
  private final A318253 mTangent = new A318253();
  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  private int mK = 0;

  /**
   * Construct the coefficient triangle of Omega polynomials.
   * @param order polynomial family order
   */
  protected A318146(final int order) {
    mOrder = order;
    mRows.add(RING.one());
  }

  /** Construct the sequence. */
  public A318146() {
    this(2);
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    if (mK == n) {
      Polynomial<Z> p = RING.zero();
      for (int j = 0; j < n; ++j) {
        final Z weight = Binomial.binomial(mOrder * n - 1, mOrder * j).multiply(mTangent.tangent(mOrder, n - j));
        p = RING.add(p, RING.multiply(mRows.get(j), weight));
      }
      mRows.add(p.shift(1));
      mK = 0;
    }
    return mRows.get(mRows.size() - 1).coeff(mK++);
  }
}
