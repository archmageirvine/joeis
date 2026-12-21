package irvine.oeis.a129;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A129172 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n such that the area between the x-axis and the path is k (n &gt;= 0, 0 &lt;= k &lt;= n^2).
 * @author Gregory Morse
 */
public class A129172 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A129172() {
    // Signed area: subtract half the change in height from each trapezoid.
    super(0, 0, n -> n * n, 1, (h, w, k) -> k + (w.endsWith("U") ? h - 1 : w.endsWith("D") ? h + 1 : -h));
  }
}
