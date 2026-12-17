package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000975;
import irvine.oeis.partition.RadixPartitions;

/**
 * A132880 a(n) = A000123( A000975(n-1) ) for n&gt;=1 with a(0)=1, where A000123(n) = number of partitions of 2n into powers of 2 and A000975(n) = n-th number without consecutive equal binary digits.
 * @author Gregory Morse
 */
public class A132880 extends Sequence0 {

  private final A000975 mIndex = new A000975();
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return RadixPartitions.count(mIndex.next().multiply(2), 2);
  }
}
