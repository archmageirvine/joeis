package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a066.A066447;

/**
 * A350310 Alternating row sums of A066448.
 * @author Gregory Morse
 */
public class A350310 extends A066447 {

  private int mN = -1;

  @Override
  public Z next() {
    // A partition with Durfee square of side k has at least k^2 cells.
    final int limit = Functions.SQRT.i(++mN);
    Z result = Z.ZERO;
    for (int k = 0; k <= limit; ++k) {
      final Z value = mB.get(mN, k);
      result = (k & 1) == 0 ? result.add(value) : result.subtract(value);
    }
    return result;
  }
}
