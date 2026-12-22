package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A131424 Triangle read by rows: T(n,k) = prime(n) + prime(k) - 3, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A131424 extends LambdaTable {

  /** Construct the sequence. */
  public A131424() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Functions.PRIME.z(n).add(Functions.PRIME.z(k)).subtract(3));
  }
}
