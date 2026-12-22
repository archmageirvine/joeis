package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143120 A000012 * (A026741 * 0^(n-k)) * A000012, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143120 extends LambdaTable {

  /** Construct the sequence. */
  public A143120() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(Z.valueOf(n).subtract(k).add(1).longValueExact(), n, j -> new Q(j,
        Functions.GCD.z(Z.valueOf(j), Z.valueOf(2))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
