package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A185390 Triangular array read by rows. T(n,k) is the number of partial functions on n labeled objects in which the domain of definition contains exactly k elements such that for all i in {1,2,3,...}, (f^i)(x) is defined.
 * @author Gregory Morse
 */
public class A185390 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A185390() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(k).pow(k)))
        .multiply(new Q(Z.valueOf(n).subtract(k).add(1)).pow(Z.valueOf(n).subtract(k)
        .subtract(1).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
