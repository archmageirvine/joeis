package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A370236 Triangle read by rows: T(n, k) is the number of partitions of genus 1 and k parts of the n-set (n &gt;= 4, 2 &lt;= k &lt;= n-2).
 * @author Gregory Morse
 */
public class A370236 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A370236() {
    super(4, 4, 2, (n, k) -> {
      final Q value = new Q(1, 6).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(2)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(k).subtract(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
