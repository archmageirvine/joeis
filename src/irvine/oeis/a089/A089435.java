package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A089435 Triangle read by rows: T(n,k) (n &gt;= 2, k &gt;= 0) is the number of non-crossing connected graphs on n nodes on a circle, having k triangles. Rows are indexed 2,3,4,...; columns are indexed 0,1,2,....
 * @author Gregory Morse
 */
public class A089435 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A089435() {
    super(2, 2, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(2), Z.valueOf(k))
        .multiply(Integers.SINGLETON.sum(0, new Q(Z.valueOf(n).subtract(k).subtract(2),
        2).floor().longValueExact(), i -> Functions.BINOMIAL.z(Z.valueOf(n).add(k).add(i).subtract(2),
        Z.valueOf(i)).multiply(Functions.BINOMIAL.z(Z.valueOf(3).multiply(n).subtract(3).subtract(k)
        .subtract(i), Z.valueOf(2).multiply(n).subtract(1).add(i))))), Z.valueOf(n).subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
