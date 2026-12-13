package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.GaussianPrimeIterator;
import irvine.oeis.Sequence1;

/**
 * A218217 a(n) = (x(n+1) - x(n))^2 + (y(n+1) - y(n))^2, where x(n)^2 + y(n)^2 = A055025(n) is norm of Gaussian prime and x(n) &gt;= y(n) &gt;= 0.
 * @author Gregory Morse
 */
public class A218217 extends Sequence1 {

  private final GaussianPrimeIterator mPrimes = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.OCTANT);
  private Zi mPrevious = mPrimes.next();

  @Override
  public Z next() {
    final Zi p = mPrimes.next();
    final Z result = p.subtract(mPrevious).abs();
    mPrevious = p;
    return result;
  }
}
