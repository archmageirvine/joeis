package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A371764 Triangle read by rows: Trace of the Akiyama-Tanigawa algorithm for powers x^3.
 * @author Gregory Morse
 */
public class A371764 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A371764() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(k)) ? new Q(Z.valueOf(n)
        .pow(3)) : new Q(Functions.BINOMIAL.z(Z.valueOf(k).add(3), Z.valueOf(k)).multiply(2))
        .multiply(new Q(Z.valueOf(3)).pow(Z.valueOf(n).subtract(k).add(1).longValueExact()))
        .subtract(new Q(Functions.BINOMIAL.z(Z.valueOf(k).add(2), Z.valueOf(k)).multiply(6))
        .multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).add(1).longValueExact())))
        .add(Z.valueOf(k).add(1).multiply(7));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
