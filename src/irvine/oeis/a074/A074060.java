package irvine.oeis.a074;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A074060 Graded dimension of the cohomology ring of the moduli space of n-pointed stable curves of genus 0 satisfying the associativity equations of physics (also known as the WDVV equations).
 * @author Sean A. Irvine
 */
public class A074060 extends Sequence3 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private int mN = 1;
  private int mM = 0;

  {
    mRows.add(RING.zero());
    mRows.add(RING.zero());
  }

  // After Eric Rains: (1 - t*F) F' = (1 + t)*F + u, with F an e.g.f. in u.
  @Override
  public Z next() {
    if (++mM + 1 >= mN) {
      Polynomial<Z> row = mN == 1 ? RING.one() : RING.multiply(mRows.get(mN), RING.onePlusXToTheN(1));
      for (int j = 2; j < mN; ++j) {
        final Polynomial<Z> t = RING.multiply(mRows.get(j), mRows.get(mN + 1 - j));
        row = RING.add(row, RING.multiply(t, Binomial.binomial(mN, j)).shift(1));
      }
      mRows.add(row);
      ++mN;
      mM = 0;
    }
    return mRows.get(mN).coeff(mM);
  }
}
