package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064989;

/**
 * A324889 a(1) = 1, and for n &gt; 1, a(n) = A276086(n) * a(A064989(n)).
 * @author Gregory Morse
 */
public class A324889 extends Sequence1 {

  private final A064989 mShift = new A064989();
  private long mN = 0;

  @Override
  public Z next() {
    Z product = Z.ONE;
    for (Z k = Z.valueOf(++mN); !k.isOne(); k = mShift.a(k)) {
      product = product.multiply(Functions.PRIMORIAL_BASE_EXP.z(k));
    }
    return product;
  }
}
