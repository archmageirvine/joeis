package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A257488 Triangle, read by rows, T(n,k) = k*Sum_{i=0..n-k} C(2*i+2*k,i)*C(n-i-1,k-1)/(i+k) for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A257488 extends LambdaTable {

  /** Construct the sequence. */
  public A257488() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(k)).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        i -> new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(i).add(Z.valueOf(2).multiply(k)),
        Z.valueOf(i)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).subtract(1), Z.valueOf(k)
        .subtract(1))), Z.valueOf(i).add(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
