package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A326568 Denominator of the average of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A326568 extends Sequence2 {

  private final A326567 mMean = new A326567();
  private long mN = 1;

  @Override
  public Z next() {
    return mMean.mean(++mN).den();
  }
}
