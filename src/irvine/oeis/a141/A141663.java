package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A141663 Regular triangle T(n,m) = abs(prime(n) - m^2), 0 &lt;= m &lt;= n-1.
 * @author Gregory Morse
 */
public class A141663 extends LambdaTable {

  /** Construct the sequence. */
  public A141663() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> Functions.PRIME.z(n).subtract(Z.valueOf(k).square()).abs());
  }
}
