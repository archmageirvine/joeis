package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A120888 Triangle read by rows: T(n,k) = gcd(k,floor(n/k)) (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A120888 extends LambdaTriangle {

  /** Construct the sequence. */
  public A120888() {
    super(1, 1, 1, (n, k) -> Functions.GCD.z(k, n / k));
  }
}
