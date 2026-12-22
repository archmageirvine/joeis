package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A259760 Triangle read by rows: T(n,k) is the number of partial idempotent mappings (of an n-chain) with breadth exactly k.
 * @author Gregory Morse
 */
public class A259760 extends LambdaTable {

  /** Construct the sequence. */
  public A259760() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Rationals.SINGLETON.sum(0, k,
        m -> new Q(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(m))).multiply(new Q(Z.valueOf(m))
        .pow(Z.valueOf(k).subtract(m).longValueExact()))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
