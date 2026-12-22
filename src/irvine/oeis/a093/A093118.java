package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A093118 Triangle T read by rows: T(m,n) = number of convex polyominoes with an m+1 X n+1 minimal bounding rectangle, m &gt; 0, n &lt;= m.
 * @author Gregory Morse
 */
public class A093118 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A093118() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).add(k).add(Z.valueOf(n).multiply(k)), Z.valueOf(n).add(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).add(Z.valueOf(2).multiply(k)),
        Z.valueOf(2).multiply(n))).subtract(new Q(Z.valueOf(2).multiply(n).multiply(k), Z.valueOf(n)
        .add(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(n)).pow(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
