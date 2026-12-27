package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A245717 Triangle read by rows: T(n,k) = gcd(n,k^2), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A245717 extends LambdaTable {

  /** Construct the sequence. */
  public A245717() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Functions.GCD.z(Z.valueOf(n), Z.valueOf(k).square()));
  }
}
