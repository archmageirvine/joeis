package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A323651 Number of elements added at n-th stage to the toothpick structure of A323650.
 * @author Gregory Morse
 */
public class A323651 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long n = mN++;
    final long k = n / 2;
    final Z count = k == 0 ? Z.ONE : Z.THREE.pow(Long.bitCount(k) - 1).multiply(4);
    return (n & 1) == 0 ? count : count.multiply2();
  }
}
