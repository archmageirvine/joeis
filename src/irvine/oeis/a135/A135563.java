package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A135563 First member of smallest n-digit prime quadruplet.
 * @author Gregory Morse
 */
public class A135563 extends Sequence2 {

  private int mN = 0;

  @Override
  public Z next() {
    Z p = Z.TEN.pow(++mN).add(1);
    while (!p.isProbablePrime() || !p.add(2).isProbablePrime() || !p.add(6).isProbablePrime() || !p.add(8).isProbablePrime()) {
      p = p.add(30);
    }
    return p;
  }
}
