package irvine.oeis.a140;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A140649 Triangle whose rows are decreasing powers of 2, followed by 0.
 * @author Gregory Morse
 */
public class A140649 extends LambdaTable {

  /** Construct the sequence. */
  public A140649() {
    super(2, 2, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = (Z.valueOf(n).compareTo(Z.valueOf(k)) > 0) ? new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k)
        .subtract(1).longValueExact()) : new Q(Z.valueOf(0));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
