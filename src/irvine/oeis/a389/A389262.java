package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a126.A126074;

/**
 * A389262 Least k such that more than half the permutations of n elements have longest cycle &lt;= k.
 * @author Gregory Morse
 */
public class A389262 extends Sequence1 {

  private final A126074 mCounts = new A126074();
  private int mN = 0;

  @Override
  public Z next() {
    final Z half = Functions.FACTORIAL.z(++mN).divide2();
    int k = 0;
    Z sum = Z.ZERO;
    while (sum.compareTo(half) <= 0) {
      sum = sum.add(mCounts.triangleElement(mN, ++k));
    }
    return Z.valueOf(k);
  }
}
