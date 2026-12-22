package irvine.oeis.a145;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A145033 T(n,k) is the number of amenable quasi-idempotent order-decreasing partial one-one transformations (of an n-chain) of height k (height(alpha) = |Im(alpha)|).
 * @author Gregory Morse
 */
public class A145033 extends LambdaTable {

  /** Construct the sequence. */
  public A145033() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(n).subtract(k)
        .multiply(Z.valueOf(k).add(1)).add(1)), Z.valueOf(n).subtract(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
