package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003309;

/**
 * A377469 a(n) = (A003309(n)-1)*a(n-1) (n &gt; 1), a(1) = 1, where A003309 are the ludic numbers.
 * @author Gregory Morse
 */
public class A377469 extends Sequence1 {

  private final A003309 mLudic = new A003309();
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z p = mLudic.next();
    if (!p.isOne()) {
      mA = mA.multiply(p.subtract(1));
    }
    return mA;
  }
}
