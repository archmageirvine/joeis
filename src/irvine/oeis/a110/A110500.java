package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A110500 n-th root of row sums in A093844.
 * @author Gregory Morse
 */
public class A110500 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final Z n = Z.valueOf(mN);
    for (Z k = Z.TWO; ; k = k.add(1)) {
      final Z twice = k.pow(mN).multiply2();
      if (twice.mod(n).isZero() && twice.subtract(2).mod(mN - 1) == 0) {
        return k;
      }
    }
  }
}
