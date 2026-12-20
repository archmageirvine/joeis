package irvine.oeis.a079;

import java.util.Collections;

import irvine.math.MemoryFunctionInt2;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.DirectArray;

/**
 * A079025 Triangular array read by rows: column sums of frequency distributions associated with number of divisors of least prime signatures.
 * @author Sean A. Irvine
 */
public class A079025 extends Sequence0 implements DirectArray {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> X1 = Polynomial.create(1, 1);
  private int mN = -1;
  private int mM = 0;
  private final MemoryFunctionInt2<Polynomial<Z>> mB = new MemoryFunctionInt2<>() {
    @Override
    protected Polynomial<Z> compute(final int n, final int m) {
      if (n == 0) {
        return RING.one();
      }
      if (m == 1) {
        return RING.pow(X1, n);
      }
      return RING.add(get(n, m - 1), RING.multiply(RING.create(Collections.nCopies(m + 1, Z.ONE)), get(n - m, Math.min(n - m, m))));
    }
  };

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return mB.get(mN, mN).coeff(mM);
  }

  @Override
  public Z a(final long n, final long k) {
    return mB.get((int) n, (int) n).coeff(k);
  }

}
