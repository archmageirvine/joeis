package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128735 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k LDU's (n &gt;= 0; 0 &lt;= k &lt;= floor((n-1)/3) for n &gt;= 1).
 * @author Gregory Morse
 */
public class A128735 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128735() {
    super(0, 1, n -> (n - 1) / 3, "LDU");
  }
}
