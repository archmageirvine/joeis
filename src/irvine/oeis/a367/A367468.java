package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A367468 Triangle read by rows: T(n,k) is the total number of movable letters in all members of the k-partitions of [n], with 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A367468 extends LambdaTable {

  /** Construct the sequence. */
  public A367468() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(1)) ? new Q(Z.valueOf(n).subtract(1)) : new Q(Z.valueOf(2)
        .multiply(n).subtract(1).multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k))), 2)
        .subtract(new Q(Functions.STIRLING2.z(Z.valueOf(n).add(1), Z.valueOf(k)), 2))
        .add(new Q(Functions.STIRLING2.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(2)), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
