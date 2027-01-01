package irvine.oeis.a216;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A216622 Square array read by antidiagonals: T(n,k) = Sum_{c|n, d|k} phi(lcm(c,d)) for n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A216622 extends LambdaArray {

  static Z sum(final int n, final int k) {
    final Z[] divisors = Jaguar.factor(k).divisors();
    Z sum = Z.ZERO;
    for (final Z c : Jaguar.factor(n).divisors()) {
      for (final Z d : divisors) {
        sum = sum.add(Functions.PHI.z(c.lcm(d)));
      }
    }
    return sum;
  }

  /** Construct the sequence. */
  public A216622() {
    super(1, 1, 1, 1, A216622::sum);
  }
}
