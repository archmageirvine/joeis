package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128747 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k peaks of height &gt;1 (n &gt;= 1; 0 &lt;= k &lt;= n-1).
 * @author Gregory Morse
 */
public class A128747 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128747() {
    super(1, 0, n -> n - 1, 1, (h, w, k) -> h > 0 && w.equals("UD") ? k + 1 : k);
  }
}
