package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A375516 a(n) is the denominator of Sum_{k = 1..n} 1 / (k*A374663(k)).
 * @author Gregory Morse
 */
public class A375516 extends Sequence0 {

  private Z mD = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    // The remaining fraction is 1/d. Subtract the reciprocal of
    // the smallest multiple d+r of n exceeding d (Sigrist, A374983).
    final Z d = mD;
    ++mN;
    final long r = mN - d.mod(mN);
    mD = d.multiply(d.add(r)).divide(r);
    return d;
  }
}
