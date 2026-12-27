package irvine.oeis.a393;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A393523 Triangle T(n,k) read by rows: number of unordered increasing trees on n nodes, with k nodes colored blue and n-k nodes colored red, such that each red node has at least two children.
 * @author Sean A. Irvine
 */
public class A393523 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private int mN = 0;
  private int mM = 0;

  {
    mRows.add(RING.zero());
    mRows.add(RING.x());
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      mM = 1;
      if (++mN > 1) {
        // Differentiate F' = (1+y) exp(F) - F - 1 to obtain F'' = F'(F'+F).
        Polynomial<Z> row = RING.zero();
        for (int j = 0; j <= mN - 2; ++j) {
          final Polynomial<Z> b = RING.add(mRows.get(j + 1), mRows.get(j));
          final Polynomial<Z> t = RING.multiply(mRows.get(mN - 1 - j), b);
          row = RING.add(row, RING.multiply(t, Binomial.binomial(mN - 2, j)));
        }
        mRows.add(row);
      }
    }
    return mRows.get(mN).coeff(mM);
  }
}
