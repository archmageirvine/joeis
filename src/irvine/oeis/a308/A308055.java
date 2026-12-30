package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A308055 a(1)=2; for n &gt; 1, a(n) is the square root of the smallest square with a(n-1) as a prefix in base 10.
 * @author Gregory Morse
 */
public class A308055 extends Sequence1 {

  private Z mA = null;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.TWO;
    } else {
      Z lo = mA;
      Z hi = mA.add(1);
      while (true) {
        final Z t = lo.subtract(1).sqrt().add(1);
        if (t.square().compareTo(hi) < 0) {
          mA = t;
          break;
        }
        lo = lo.multiply(10);
        hi = hi.multiply(10);
      }
    }
    return mA;
  }
}
