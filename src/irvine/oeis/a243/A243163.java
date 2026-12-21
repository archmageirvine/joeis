package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A243163 Triangle read by rows: T(n,k) = binomial(k,n-k)*binomial(n+2*k,n+k) /(n+k+1), n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A243163 extends LambdaTable {

  /** Construct the sequence. */
  public A243163() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(n).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(k).add(n), Z.valueOf(n).add(k))),
        Z.valueOf(n).add(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
