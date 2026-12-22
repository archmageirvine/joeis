package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A277219 Triangle read by rows: T(n,k) is the number of independent sets of size k over all simple labeled graphs on n nodes, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A277219 extends LambdaTable {

  /** Construct the sequence. */
  public A277219() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(2)).pow(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(2)).longValueExact())
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).divide(new Q(Z.valueOf(2))
        .pow(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(2)).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
