package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A055349 Triangle of labeled mobiles (circular rooted trees) with n nodes and k leaves.
 * @author Sean A. Irvine
 */
public class A055349 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  private int mN = 1;
  private int mM = 0;

  {
    mRows.add(Polynomial.create(0, 1));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      // A = x*y - x*log(1-A); differentiate (A/x) to obtain the labelled recurrence.
      Polynomial<Z> row = RING.multiply(mRows.get(mN - 1), Z.valueOf((long) mN * (mN + 1)));
      for (int j = 1; j < mN; ++j) {
        final Z c = Binomial.binomial(mN + 1, j).multiply(mN - j);
        row = RING.add(row, RING.multiply(RING.multiply(mRows.get(j - 1), mRows.get(mN - j)), c));
      }
      final Polynomial<Z> t = RING.empty();
      for (final Z c : row) {
        t.add(c.divide(mN));
      }
      mRows.add(t);
      ++mN;
      mM = 1;
    }
    return mRows.get(mN - 1).coeff(mM);
  }
}
