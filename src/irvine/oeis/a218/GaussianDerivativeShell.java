package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.Sequence0;

/**
 * The arithmetic derivative along consecutive shells of constant Manhattan distance.
 * @author Gregory Morse
 */
class GaussianDerivativeShell extends Sequence0 {

  private final boolean mImaginary;
  private long mRadius = 0;
  private long mPosition = 0;

  GaussianDerivativeShell(final boolean imaginary) {
    mImaginary = imaginary;
  }

  @Override
  public Z next() {
    if (mRadius == 0) {
      ++mRadius;
      return Z.ZERO;
    }
    final long k = mPosition % mRadius;
    final Zi point = new Zi(mRadius - k, k).multiply(Zi.I.pow(mPosition / mRadius));
    if (++mPosition == 4 * mRadius) {
      ++mRadius;
      mPosition = 0;
    }
    final Zi v = GaussianFactorization.derivative(point);
    return mImaginary ? v.im() : v.re();
  }
}
