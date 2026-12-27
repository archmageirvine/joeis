package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A140356 Triangle T(n,m) read by rows: m! if m &lt;= floor(n/2), and (n-m)! otherwise.
 * @author Gregory Morse
 */
public class A140356 extends LambdaTriangle {

  /** Construct the sequence. */
  public A140356() {
    super(0, (n, k) -> Functions.FACTORIAL.z(Math.min(k, n - k)));
  }
}
