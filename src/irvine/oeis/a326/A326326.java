package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A326326 T(n, k) = [x^k] Sum_{j=0..n} Pochhammer(x, j), for 0 &lt;= k &lt;= n, triangle read by rows.
 * @author Gregory Morse
 */
public class A326326 extends LambdaTriangle {

  /** Construct the sequence. */
  public A326326() {
    super(0, (n, k) -> Integers.SINGLETON.sum(k, n, i -> Functions.STIRLING1.z(i, k).abs()));
  }
}
