package irvine.oeis.a129;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A129170 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n such that the sum of the height of the peaks is k (n &gt;= 0; n &lt;= k &lt;= floor((n+1)^2/4)).
 * @author Gregory Morse
 */
public class A129170 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A129170() {
    // The initial zero columns are included, as in the examples and Maple program.
    super(0, 0, n -> (n + 1) * (n + 1) / 4, 1, (h, w, k) -> w.equals("UD") ? k + h + 1 : k);
  }
}
