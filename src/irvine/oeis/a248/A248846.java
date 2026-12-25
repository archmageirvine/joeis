package irvine.oeis.a248;

import irvine.oeis.triangle.BoundedBinOccupancyTriangle;

/**
 * A248846 Triangle read by rows: T(m,n) = number of ways of distributing n distinguishable balls into m distinguishable bins of size 4 where empty bins are permitted (m &gt;= 1, 1 &lt;= n &lt;= 4m).
 * @author Gregory Morse
 */
public class A248846 extends BoundedBinOccupancyTriangle {

  /** Construct the sequence. */
  public A248846() {
    super(4);
  }
}
