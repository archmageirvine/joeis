package irvine.oeis.a222;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A222617 Number of integers k &lt; n whose Collatz (3x+1) trajectory contains n.
 * @author Gregory Morse
 */
public class A222617 extends Sequence1 {

  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z x = mN;
    while (!x.isOne()) {
      x = Functions.COLLATZ.z(x);
      if (x.compareTo(mN) > 0) {
        mCounts.merge(x, Z.ONE, Z::add);
      }
    }
    final Z count = mCounts.remove(mN);
    return count == null ? Z.ZERO : count;
  }
}
