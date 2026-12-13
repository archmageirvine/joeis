package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A064579 Inverse permutation to A054082.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A064579 extends Sequence1 implements DirectSequence {

  private Z mN = Z.ZERO;

  @Override
  public Z a(final Z n) {
    if (n.compareTo(Z.TWO) <= 0) {
      return Z.THREE.subtract(n);
    }
    // A054082 puts the upper and lower Wythoff terms plus 2 at
    // positions 2*k+1 and 2*k+2, respectively, for k >= 1.
    final Z y = n.subtract(2);
    final Z z = y.add(1);
    // The number of lower Wythoff terms <= y is floor((y+1)/phi).
    final Z k = z.square().multiply(5).sqrt().subtract(z).divide2();
    final Z lower = k.square().multiply(5).sqrt().add(k).divide2();
    return lower.equals(y) ? k.multiply2().add(2) : y.subtract(k).multiply2().add(1);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
