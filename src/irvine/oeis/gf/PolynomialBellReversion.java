package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Rows of coefficients of the polynomial e.g.f. A satisfying
 * A = x + Sum_{k &gt;= 2} w(k) A^k/k!, with weights allowed to depend
 * on the preceding row polynomials.
 * @author Gregory Morse
 */
public abstract class PolynomialBellReversion extends AbstractSequence {

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<List<Polynomial<Z>>> mBell = new ArrayList<>();
  private int mK = -1;

  /**
   * Construct the sequence.
   * @param offset first index
   */
  protected PolynomialBellReversion(final int offset) {
    super(offset);
    mBell.add(List.of(RING.one()));
  }

  /**
   * Weight of the given power.
   * @param k power
   * @param previous row polynomial of index k-1
   * @return weight
   */
  protected abstract Polynomial<Z> weight(int k, Polynomial<Z> previous);

  private void step() {
    // Store the partial Bell polynomials n! [x^n] A^k/k!.
    final int n = mBell.size();
    final List<Polynomial<Z>> row = new ArrayList<>();
    row.add(RING.zero());
    row.add(n == 1 ? RING.one() : RING.zero());
    for (int k = 2; k <= n; ++k) {
      Polynomial<Z> b = RING.zero();
      for (int j = 1; j <= n - k + 1; ++j) {
        b = RING.add(b, RING.multiply(RING.multiply(mBell.get(j).get(1), mBell.get(n - j).get(k - 1)), Binomial.binomial(n - 1, j - 1)));
      }
      row.add(b);
      row.set(1, RING.add(row.get(1), RING.multiply(weight(k, mBell.get(k - 1).get(1)), b)));
    }
    mBell.add(row);
  }

  @Override
  public Z next() {
    if (mBell.size() == 1 || ++mK > mBell.get(mBell.size() - 1).get(1).degree()) {
      step();
      mK = 0;
    }
    return mBell.get(mBell.size() - 1).get(1).coeff(mK);
  }
}
