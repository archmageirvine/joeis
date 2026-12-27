package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a026.A026820;

/**
 * A152146 Triangle read by rows: T(n,k) (n &gt;= 0, 0 &lt;= k &lt;= n) = number of partitions of 2n into 2k odd parts.
 * @author Gregory Morse
 */
public class A152146 extends Sequence0 {

  private final A026820 mPartitions = new A026820();
  private long mN = -1;
  private long mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    // Subtract one from each odd part and halve the remainder.
    return mK == 0 ? (mN == 0 ? Z.ONE : Z.ZERO) : mPartitions.a(mN - mK, 2 * mK);
  }
}
