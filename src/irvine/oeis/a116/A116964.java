package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A116964 Sum of all n-digit Lucas numbers.
 * @author Gregory Morse
 */
public class A116964 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z limit = Z.TEN.pow(++mN);
    final Z start = limit.divide(10);
    Z sum = Z.ZERO;
    for (long k = 0; ; ++k) {
      final Z l = Functions.LUCAS.z(k);
      if (l.compareTo(limit) >= 0) {
        return sum;
      }
      if (l.compareTo(start) >= 0) {
        sum = sum.add(l);
      }
    }
  }
}
