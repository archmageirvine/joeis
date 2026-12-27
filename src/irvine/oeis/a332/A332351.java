package irvine.oeis.a332;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332351 Triangle read by rows: T(m,n) = Sum_{-m&lt;i&lt;m, -n&lt;j&lt;n, gcd{i,j}=1} (m-|i|)*(n-|j|)/2, m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A332351 extends LambdaTriangle {

  private A332351(final A332350 triangle) {
    super(1, 1, 1, (m, n) -> triangle.a(m, n).divide2());
  }

  /** Construct the sequence. */
  public A332351() {
    this(new A332350());
  }
}
