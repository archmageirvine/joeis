package irvine.oeis.a049;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A049464 Number of n-photon quenched skeletons.
 * @author Sean A. Irvine
 */
public class A049464 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private Z mSquare = Z.ZERO;

  @Override
  public Z next() {
    final int n = mA.size();
    if (n <= 1) {
      mA.add(Z.valueOf(n));
      return Z.ONE;
    }
    // (1+2x)A = x + (1+x)A^2 + x*(A^2)'.
    Z square = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      square = square.add(mA.get(k).multiply(mA.get(n - k)));
    }
    final Z t = square.multiply(n + 1).add(mSquare).subtract(mA.get(n - 1).multiply2());
    mSquare = square;
    mA.add(t);
    return t;
  }
}
