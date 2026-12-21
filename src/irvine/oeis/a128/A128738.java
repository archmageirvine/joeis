package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128738 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n having k DD's (0 &lt;= k &lt;= n-1 for n &gt;= 1).
 * @author Gregory Morse
 */
public class A128738 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128738() {
    super(0, 0, n -> Math.max(0, n - 1), "DD");
  }
}
