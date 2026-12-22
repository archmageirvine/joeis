package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A105658 a(n) = (Product_{i=1..n} i^i) / denominator( Sum_{j=1..n} j*(j+1)/2 / (Product_{k=0..j-1} j!/k!) ).
 * @author Gregory Morse
 */
public class A105658 extends Sequence0 implements DirectSequence {

  private long mN = -1;
  private Z mProduct = Z.ONE;
  private Z mNumerator = Z.ZERO;

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    return new A105658().skip(n).next();
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z n = Z.valueOf(mN);
    final Z factor = n.pow(mN);
    // Both products in the definition grow by n^n, so scale the sum by the common product.
    mProduct = mProduct.multiply(factor);
    mNumerator = mNumerator.multiply(factor).add(n.multiply(n.add(1)).divide2());
    return mProduct.gcd(mNumerator);
  }
}
