package irvine.oeis.a332;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332353 Triangle read by rows: T(m,n) = Sum_{-m&lt;i&lt;m, -n&lt;j&lt;n, gcd{i,j}=2} (m-|i|)*(n-|j|)/2, m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A332353 extends LambdaTriangle {

  /** Construct the sequence. */
  public A332353() {
    super(1, 1, 1, (m, n) -> A332352.count(m, n).divide2());
  }
}
