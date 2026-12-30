package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A373844 Triangle read by rows: T(n,k) = A276086(1 + A002110(n) + A002110(k)), 1 &lt;= k &lt;= n, where A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A373844 extends LambdaTriangle {

  /** Construct the sequence. */
  public A373844() {
    super(1, 1, 1, (n, k) -> Functions.PRIME.z(n + 1).multiply(Functions.PRIME.z(k + 1)).multiply2());
  }
}
