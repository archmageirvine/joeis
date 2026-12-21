package irvine.oeis.a145;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A145895 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n and having k UDU and DUD's (here U=(1,1), D=(1,-1); 0 &lt;= k &lt;= 2n-2).
 * @author Gregory Morse
 */
public class A145895 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A145895() {
    super(0, 0, 2, n -> Math.max(0, 2 * n - 2), (x, y, r, s) -> x > 1 && r == -s ? 1 : 0);
  }
}
