package irvine.oeis.a338;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A338369 Triangle read by rows: T(n,k) = (Sum_{i=0..n-k}(1+k*i)^3)/(Sum_{i=0..n-k} (1+k*i)) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A338369 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A338369() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(), i -> Z.valueOf(k)
        .multiply(i).add(1).pow(3)), Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        i -> Z.valueOf(k).multiply(i).add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
