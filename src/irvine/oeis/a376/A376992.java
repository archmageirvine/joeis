package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376992 a(n) is the least n-digit prime of the form j^2 + (j+1)^2.
 * @author Gregory Morse
 */
public class A376992 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z min = Z.TEN.pow(mN++);
    Z k = min.multiply2().subtract(1).sqrt().or(Z.ONE);
    while (true) {
      final Z p = k.square().add(1).divide2();
      if (p.compareTo(min) >= 0 && p.isProbablePrime()) {
        return p;
      }
      k = k.add(2);
    }
  }
}
