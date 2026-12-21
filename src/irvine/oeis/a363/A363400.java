package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A363400 Triangle read by rows. T(n, k) = [x^k] P(n, x), where P(n, x) = Sum_{k=0..n} 2^(n - k) * Sum_{j=0..k} (x^j * binomial(k, j) * ((2 - (n mod 2)) * j + 1)^n).
 * @author Gregory Morse
 */
public class A363400 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A363400() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(2).multiply(k).add(1).subtract(Z.valueOf(n).mod(Z.valueOf(2)).multiply(k)))
        .pow(Z.valueOf(n).subtract(1).longValueExact()).multiply(Integers.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(k).longValueExact(), j -> Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j))))
        .multiply(Z.valueOf(2).multiply(k).add(1).subtract(Z.valueOf(n).mod(Z.valueOf(2)).multiply(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
