package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000123;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111414 f(f(n+1))-f(f(n)), where f(m) = binary partition(m) = A000123(m).
 * @author Gregory Morse
 */
public class A111414 extends Sequence0 {

  private final A000123 mIndex = new A000123();
  private Z mPrevious = RadixPartitions.count(mIndex.next().multiply2(), 2);

  @Override
  public Z next() {
    final Z old = mPrevious;
    mPrevious = RadixPartitions.count(mIndex.next().multiply2(), 2);
    return mPrevious.subtract(old);
  }
}
