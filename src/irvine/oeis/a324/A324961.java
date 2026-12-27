package irvine.oeis.a324;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A324961 a(n) is the coefficient of y^n in Product_{k=0..n-1} (1 + (k+2)*y + y^2), for n &gt;= 0.
 * @author Gregory Morse
 */
public class A324961 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mProduct = RING.one();
  private int mN;
  private final int mShift;

  protected A324961(final int shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A324961() {
    this(0);
  }

  @Override
  public Z next() {
    final int n = mN++;
    if (n + mShift > 0) {
      mProduct = RING.multiply(mProduct, Polynomial.create(1, n + mShift + 1, 1));
    }
    return mProduct.coeff(n);
  }
}
