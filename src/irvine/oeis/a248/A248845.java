package irvine.oeis.a248;

import irvine.oeis.triangle.BoundedBinOccupancyTriangle;

/**
 * A248845 Triangle read by rows: T(m,n) = number of ways of distributing n distinguishable balls into m distinguishable bins of size 3 where empty bins are permitted (m &gt;= 1, 1 &lt;= n &lt;= 3m).
 * @author Gregory Morse
 */
public class A248845 extends BoundedBinOccupancyTriangle {

  /** Construct the sequence. */
  public A248845() {
    super(3);
  }
}
