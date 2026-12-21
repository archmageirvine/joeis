package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128745 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having height of the last peak equal to k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A128745 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128745() {
    super(1, 1, n -> n, 1, (h, w, k) -> w.equals("UD") ? h + 1 : k);
  }
}
