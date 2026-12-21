package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128722 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k hills (i.e., peaks at level 1) (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A128722 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128722() {
    super(0, 0, n -> n, 1, (h, w, k) -> h == 0 && w.equals("UD") ? k + 1 : k);
  }
}
