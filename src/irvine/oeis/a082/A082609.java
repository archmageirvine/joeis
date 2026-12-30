package irvine.oeis.a082;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.CubicCongruence;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A082609 Begin with 1 and then smallest number not included earlier such that a(n)*a(n+1) -1 is a cube.
 * @author Gregory Morse
 */
public class A082609 extends Sequence0 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mA = null;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.ONE;
    } else if (mA.isOne()) {
      mA = Z.TWO;
    } else {
      // Negate the cube roots of unity and try each class in increasing order.
      Z best = null;
      for (final Z s : CubicCongruence.solve(Z.ONE, mA)) {
        Z r = mA.subtract(s);
        Z x = r.pow(3).add(1).divide(mA);
        while (mUsed.contains(x)) {
          r = r.add(mA);
          x = r.pow(3).add(1).divide(mA);
        }
        if (best == null || x.compareTo(best) < 0) {
          best = x;
        }
      }
      mA = best;
    }
    mUsed.add(mA);
    return mA;
  }
}
