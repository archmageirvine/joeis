package irvine.oeis.a332;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A332082 a(n) = Sum_{1 &lt;= m &lt;= n} Sum_{1 &lt;= k &lt;= n+1-m} m*R(k,n+1), where R(k,b) = (b^k - 1)/(b - 1) is the base-b repunit of length k.
 * @author Gregory Morse
 */
public class A332082 extends LambdaSequence {

  /** Construct the sequence. */
  public A332082() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(1, n, m -> new Q(Z.valueOf(n).add(1).subtract(m).multiply(Z.valueOf(n)
        .add(1).multiply(Z.valueOf(n).add(1).pow(m).subtract(1)).subtract(Z.valueOf(m).multiply(n))),
        Z.valueOf(n).square()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
