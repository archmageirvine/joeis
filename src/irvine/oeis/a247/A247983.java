package irvine.oeis.a247;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A247983 Least number k such that log(2) - sum{1/(h*2^h), h=1..k} &lt; 1/2^n.
 * @author Gregory Morse
 */
public class A247983 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;
  private Q mSum = Q.ZERO;

  @Override
  public Z next() {
    final CR limit = CR.ONE.shiftRight(++mN);
    while (CR.LOG2.subtract(mSum).compareTo(limit) >= 0) {
      mSum = mSum.add(new Q(1, Z.valueOf(++mK).shiftLeft(mK)));
    }
    return Z.valueOf(mK);
  }
}
