package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A355639 a(n) is the least k &gt; 0 such that the balanced ternary expansion of k*n contains as many negative trits as positive trits.
 * @author Gregory Morse
 */
public class A355639 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    long k = 1;
    while (BalancedTernaryArithmetic.digitSum(Math.multiplyExact(k, mN)) != 0) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
