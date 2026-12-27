package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341921 Number of simple strong triangulations of a fixed hexagon with n interior nodes.
 * @author Gregory Morse
 */
public class A341921 extends LambdaSequence {

  /** Construct the sequence. */
  public A341921() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).square().multiply(23).subtract(Z.valueOf(32).multiply(n)).add(14).multiply(6)
        .multiply(Functions.BINOMIAL.z(Z.THREE.multiply(n), Z.valueOf(n))), Z.valueOf(n).add(1)
        .multiply(Z.valueOf(n).add(2)).multiply(Z.TWO.multiply(n).add(1)).multiply(Z.TWO
        .multiply(n).add(3)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
