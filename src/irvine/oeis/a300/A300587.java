package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.GaussianPrimeIterator;
import irvine.oeis.Sequence1;

/**
 * A300587 Real part of the n-th Gaussian prime x + i*y, x &gt;= y &gt;= 0, ordered by norm x^2 + y^2.
 * @author Gregory Morse
 */
public class A300587 extends Sequence1 {

  private final GaussianPrimeIterator mPrimes = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.OCTANT);

  @Override
  public Z next() {
    return mPrimes.next().re();
  }
}
