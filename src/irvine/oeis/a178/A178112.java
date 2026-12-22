package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A178112 Number triangle T(n,k)=C(floor(n/2),floor(k/2))*(1+(-1)^(n-k))/2.
 * @author Gregory Morse
 */
public class A178112 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A178112() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(new Q(n, 2).floor(), new Q(k, 2).floor()).multiply(Z.NEG_ONE
        .pow(Z.valueOf(n).subtract(k)).add(1)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
