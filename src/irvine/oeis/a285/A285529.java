package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A285529 Triangle read by rows: T(n,k) is the number of nodes of degree k counted over all simple labeled graphs on n nodes, n&gt;=1, 0&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A285529 extends LambdaTable {

  /** Construct the sequence. */
  public A285529() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k)).multiply(n))
        .multiply(new Q(Z.valueOf(2)).pow(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1),
        Z.valueOf(2)).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
