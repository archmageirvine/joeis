package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.DistinctShapeTableaux;

/**
 * A219311 Number T(n,k) of standard Young tableaux for partitions of n into exactly k distinct parts; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=A003056(n), read by rows.
 * @author Gregory Morse
 */
public class A219311 extends Sequence0 {

  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if ((long) mK * (mK + 1) / 2 > mN) {
      ++mN;
      mK = 0;
    }
    return DistinctShapeTableaux.count(mN, mK++, 1, mN);
  }
}
