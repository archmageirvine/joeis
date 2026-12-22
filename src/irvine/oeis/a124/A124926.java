package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A124926 Triangle read by rows: T(n,k) = binomial(n,k)*r(k), where r(k) are the Riordan numbers (r(k) = A005043(k); 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A124926 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A124926() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Integers.SINGLETON.sum(0, k,
        j -> Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(k).add(1), Z.valueOf(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k).subtract(j).multiply(2), Z.valueOf(k).subtract(j))))),
        Z.valueOf(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
