package irvine.oeis.a129;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A129161 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having height k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A129161 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A129161() {
    super(1, 1, n -> n, 1, (h, w, k) -> Math.max(h, k));
  }
}
