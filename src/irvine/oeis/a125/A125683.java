package irvine.oeis.a125;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A125683 Numerator of Sum_{k=1..n} (-1)^(k+1) * 1/(k*(k+1)).
 * @author Gregory Morse
 */
public class A125683 extends Sequence1 {

  private long mN;
  private Q mSum = Q.ZERO;

  @Override
  public Z next() {
    ++mN;
    final Z denominator = Z.valueOf(mN).multiply(mN + 1);
    mSum = mSum.add(new Q(Z.NEG_ONE.pow(mN - 1), denominator));
    return mSum.num();
  }
}
