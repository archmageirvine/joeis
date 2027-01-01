package irvine.oeis.a182;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005101;

/**
 * A182227 Sum of divisors of the abundant number m = A005101(n) which are smaller than its abundance A033880(m).
 * @author Gregory Morse
 */
public class A182227 extends A005101 {

  @Override
  public Z next() {
    final Z n = super.next();
    final Z excess = Functions.SIGMA1.z(n).subtract(n.multiply2());
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.compareTo(excess) >= 0) {
        break;
      }
      sum = sum.add(d);
    }
    return sum;
  }
}
