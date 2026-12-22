package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A176850 a(n,k) is the number of ways to choose integers i,j from {0,1,...,k} such that the inequalities |i-j| &lt;= n &lt;= i+j are satisfied.
 * @author Gregory Morse
 */
public class A176850 extends LambdaTable {

  /** Construct the sequence. */
  public A176850() {
    super(0, 0, r -> new Integer[] {0, 2 * r}, (n, k) -> {
      final Q value = (Z.valueOf(k).compareTo(Z.valueOf(n)) <= 0) ? new Q(3, 2).negate().multiply(Z.valueOf(k).pow(2))
        .add(Z.valueOf(2).multiply(n).multiply(k)).add(new Q(k, 2)).add(n).add(1) : new Q(Z.valueOf(2)
        .multiply(n).subtract(k).add(1).multiply(Z.valueOf(2).multiply(n).subtract(k).add(2)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
