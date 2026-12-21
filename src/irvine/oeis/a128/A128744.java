package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128744 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having height of the first peak equal to k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A128744 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128744() {
    super(1, 1, n -> n, 1, (h, w, k) -> k == 0 && w.equals("UD") ? h + 1 : k);
  }
}
