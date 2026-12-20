package irvine.oeis.a082;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002387;

/**
 * A082912 Least k such that H(k) &gt; 10^n, where H(k) is the harmonic number Sum_{i=1..k} 1/i.
 * @author Georg Fischer
 */
public class A082912 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.TWO;
    }
    final Z target = Z.TEN.pow(mN);
    final CR x = CR.valueOf(target).subtract(CR.GAMMA).exp();
    final Z k = x.round();
    final Z j = k.subtract(1);
    // log(k+1/2) < H(k)-gamma and H(j)-gamma < log(j)+1/(2j).
    // Since exp(t) < 1/(1-t) for 0 < t < 1, check both sides of the crossing.
    if (x.multiply(2).compareTo(CR.valueOf(k.multiply2().add(1)), -64) < 0
      && x.multiply(j.multiply2().subtract(1)).compareTo(CR.valueOf(j.square().multiply2()), -64) > 0) {
      return k;
    }
    return new A002387().skip(target.longValueExact()).next();
  }
}
