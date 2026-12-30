package irvine.oeis.a059;

import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A059079 Number of n-element T_0-antichains on a labeled set.
 * @author Gregory Morse
 */
public class A059079 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Map.Entry<Integer, Z> e : A059048.weights(++mN).entrySet()) {
      // Sum of falling factorials of the number of available columns.
      Z ways = Z.ONE;
      for (int j = 1; j <= e.getKey(); ++j) {
        ways = ways.multiply(j).add(1);
      }
      sum = sum.add(e.getValue().multiply(ways));
    }
    return sum.divide(Functions.FACTORIAL.z(mN));
  }
}
