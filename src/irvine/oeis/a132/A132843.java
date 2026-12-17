package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a037.A037480;
import irvine.oeis.partition.RadixPartitions;

/**
 * A132843 a(n) = A005704( A037480(n) ) for n&gt;0 with a(0)=1, where A005704 = number of partitions of 3n into powers of 3 and A037480(n) = n-th number having alternating base-3 digits 1, 2 (starting with '1').
 * @author Gregory Morse
 */
public class A132843 extends Sequence0 {

  private final A037480 mIndex = new A037480();
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return RadixPartitions.count(mIndex.next().multiply(3), 3);
  }
}
