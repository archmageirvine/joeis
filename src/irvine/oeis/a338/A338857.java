package irvine.oeis.a338;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A338857 With S(n,k) = Sum_{n&lt;=j&lt;=k} 1/(2*j+1), a(n)=k+1 such that S(n,k-1) &lt; 1 &lt;= S(n,k) for n&gt;=0 and a(0)=1.
 * @author Gregory Morse
 */
public class A338857 extends Sequence0 {

  private long mN = 0;
  private long mK = 0;
  private Q mSum = Q.ZERO;

  @Override
  public Z next() {
    while (mSum.compareTo(Q.ONE) < 0) {
      mSum = mSum.add(new Q(1, 2 * mK++ + 1));
    }
    mSum = mSum.subtract(new Q(1, 2 * mN++ + 1));
    return Z.valueOf(mK);
  }
}
