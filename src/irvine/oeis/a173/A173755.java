package irvine.oeis.a173;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A173755 Table read by rows, T(n,k) = (-1)^(n-k)*2^(2*k-bw(k)), where bw(k) is the binary weight of k (A000120).
 * @author Gregory Morse
 */
public class A173755 extends LambdaTable {

  /** Construct the sequence. */
  public A173755() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k))).multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(2)
        .multiply(k)
        .subtract(Z.valueOf(k).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
