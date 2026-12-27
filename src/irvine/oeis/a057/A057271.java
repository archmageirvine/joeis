package irvine.oeis.a057;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A057271 Triangle T(n,k) of number of digraphs with a source and a sink on n labeled nodes and k arcs, k=0,1,..,n*(n-1).
 * @author Sean A. Irvine
 */
public class A057271 extends A057273 {

  private final List<Polynomial<Z>> mInitial = new ArrayList<>();
  private final List<Polynomial<Z>> mBoth = new ArrayList<>();
  private int mN = 0;
  private int mM = 0;
  private Polynomial<Z> mRow;

  private Polynomial<Z> initFinally(final int n) {
    // Graphic product of the marked and single-source series, then
    // divide by B = exp(-S) and correct by S - S^2.
    mInitial.add(initially(n));
    Polynomial<Z> sum = ARCS.zero();
    Polynomial<Z> correction = strong(n);
    for (int k = 1; k < n; ++k) {
      final Z choose = Binomial.binomial(n, k);
      final Polynomial<Z> cross = ARCS.pow(ARCS.onePlusXToTheN(1), (long) k * (n - k));
      final Polynomial<Z> t = ARCS.multiply(ARCS.multiply(marked(k), cross), mInitial.get(n - k - 1));
      final Polynomial<Z> u = ARCS.multiply(inverse(k), mBoth.get(n - k - 1));
      sum = ARCS.add(sum, ARCS.multiply(ARCS.subtract(t, u), choose));
      correction = ARCS.subtract(correction, ARCS.multiply(ARCS.multiply(strong(k), strong(n - k)), choose));
    }
    mBoth.add(sum);
    return ARCS.add(sum, correction);
  }

  @Override
  public Z next() {
    if (++mM > mN * (mN - 1)) {
      mRow = initFinally(++mN);
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
