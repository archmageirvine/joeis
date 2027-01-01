package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003963;

/**
 * A324933 Denominator in the division of n by the product of prime indices of n.
 * @author Gregory Morse
 */
public class A324933 extends Sequence1 {

  private final A003963 mProduct = new A003963();
  private long mN = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final Z d = mProduct.next();
    return d.divide(n.gcd(d));
  }
}
