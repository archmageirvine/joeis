package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128753 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k UDUDU's (n &gt;= 0; 0 &lt;= k &lt;= n-2 for n &gt;= 2).
 * @author Gregory Morse
 */
public class A128753 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128753() {
    super(0, 0, n -> Math.max(0, n - 2), "UDUDU");
  }
}
