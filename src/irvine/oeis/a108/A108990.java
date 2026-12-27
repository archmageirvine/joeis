package irvine.oeis.a108;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A108990 Triangle, read by rows, where the g.f. of row n, R_n(x), is a polynomial of degree n that satisfies: [x^k] R_{n+1}(x) = [x^k] (1 + x*R_n(x))^(n+1) for k=0..n+1, with R_0(x) = 1.
 * @author Gregory Morse
 */
public class A108990 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mRow = RING.one();
  private int mN;
  private int mK;

  @Override
  public Z next() {
    if (mK > mN) {
      ++mN;
      mRow = RING.pow(RING.add(RING.one(), mRow.shift(1)), mN, mN);
      mK = 0;
    }
    return mRow.coeff(mK++);
  }
}
