package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128741 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k returns to the x-axis (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A128741 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128741() {
    super(1, 1, n -> n, 1, (h, w, k) -> h == 0 ? k + 1 : k);
  }
}
