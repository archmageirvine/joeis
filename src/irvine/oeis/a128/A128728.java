package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128728 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k UDL's (n &gt;= 0; 0 &lt;= k &lt;= floor((n+1)/2)).
 * @author Gregory Morse
 */
public class A128728 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128728() {
    // Row width as in the comment and Maple program.
    super(0, 0, n -> (n + 1) / 3, "UDL");
  }
}
