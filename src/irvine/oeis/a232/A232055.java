package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A232055 Triangular array read by rows: T(n,k) is the number of forests of rooted labeled trees such that the vertex labeled with 1 is in a component (rooted tree) of size k, n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A232055 extends LambdaTable {

  /** Construct the sequence. */
  public A232055() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))
        .multiply(Z.valueOf(k).pow(Z.valueOf(k).subtract(1)))).multiply(new Q(Z.valueOf(n).subtract(k)
        .add(1)).pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
