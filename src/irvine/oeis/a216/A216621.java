package irvine.oeis.a216;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A216621 Triangle read by rows, n &gt;= 1, 1 &lt;= k &lt;= n, T(n,k) = Sum_{c|n,d|k} phi(gcd(c,d)).
 * @author Gregory Morse
 */
public class A216621 extends LambdaTriangle {

  /** Construct the sequence. */
  public A216621() {
    super(1, 1, 1, A216620::sum);
  }
}
