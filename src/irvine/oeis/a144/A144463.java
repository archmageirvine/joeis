package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A144463 Triangle T(n,m) read by rows: T(n,m)= A013609(n,m) if m &lt;= n/2, T(n,m)= T(n,n-m) otherwise.
 * @author Gregory Morse
 */
public class A144463 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A144463() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(new Q(Z.valueOf(2))
        .pow(((Z.valueOf(k).compareTo(new Q(n, 2).floor()) <= 0) ? Z.valueOf(k) : Z.valueOf(n)
        .subtract(k)).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
