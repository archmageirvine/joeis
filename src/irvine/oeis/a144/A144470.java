package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A144470 Triangle t(n,m) read by rows: t(n,m) = binomial(n,m)*3^m if m &lt;= n/2, else t(n,m) = t(n,n-m).
 * @author Gregory Morse
 */
public class A144470 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A144470() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(new Q(Z.valueOf(3))
        .pow(((Z.valueOf(k).compareTo(new Q(n, 2).floor()) <= 0) ? Z.valueOf(k) : Z.valueOf(n)
        .subtract(k)).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
