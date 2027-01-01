package irvine.oeis.a327;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a326.A326567;

/**
 * A327485 Product of means of integer partitions with Heinz numbers from 2 to n.
 * @author Gregory Morse
 */
public class A327485 extends Sequence2 {

  private final A326567 mMean = new A326567();
  private Z mProduct = Z.ONE;
  private long mN = 1;

  @Override
  public Z next() {
    final Q q = mMean.mean(++mN);
    mProduct = mProduct.multiply(q.num()).divide(q.den());
    return mProduct;
  }
}
