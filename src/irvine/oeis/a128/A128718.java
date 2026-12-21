package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128718 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k UU's (doublerises) (n &gt;= 1; 0 &lt;= k &lt;= n-1).
 * @author Gregory Morse
 */
public class A128718 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128718() {
    super(1, 1, n -> n - 1, "UU");
  }
}
