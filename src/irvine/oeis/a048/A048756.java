package irvine.oeis.a048;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A048756 Prime repunits in ascending prime bases (written in decimal).
 * @author Georg Fischer
 */
public class A048756 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private Z mLength = Z.TWO;

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    mLength = p.pow(mLength).subtract(1).divide(p.subtract(1));
    return mLength;
  }
}
