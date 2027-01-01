package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a049.A049020;

/**
 * A124526 Triangle, read by rows, where T(n,k) = A049020([n/2],k)*A049020([(n+1)/2],k).
 * @author Gregory Morse
 */
public class A124526 extends Sequence0 {

  private final DirectSequence mA = DirectSequence.create(new A049020());
  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN / 2) {
      ++mN;
      mK = 0;
    }
    final long j = mN / 2;
    final long index = j * (j + 1) / 2 + mK;
    return mA.a(index).multiply(mA.a((mN & 1) == 0 ? index : index + j + 1));
  }
}
