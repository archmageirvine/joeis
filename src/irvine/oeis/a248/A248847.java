package irvine.oeis.a248;

import irvine.oeis.triangle.BoundedBinOccupancyTriangle;

/**
 * A248847 Triangle read by rows: T(m,n) = number of ways of distributing n distinguishable balls into m distinguishable bins of size 5 where empty bins are permitted (m &gt;= 1, 1 &lt;= n &lt;= 5m).
 * @author Gregory Morse
 */
public class A248847 extends BoundedBinOccupancyTriangle {

  /** Construct the sequence. */
  public A248847() {
    super(5);
  }
}
