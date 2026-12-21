package irvine.oeis.a129;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A129168 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n having k UU's starting at level 0 (i.e., doublerises at level 1; n &gt;= 0, 0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A129168 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A129168() {
    super(0, 0, n -> n / 2, 1, (h, w, k) -> h == 2 && w.equals("UU") ? k + 1 : k);
  }
}
