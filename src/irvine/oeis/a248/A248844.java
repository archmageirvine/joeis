package irvine.oeis.a248;

import irvine.oeis.triangle.BoundedBinOccupancyTriangle;

/**
 * A248844 Triangle read by rows: T(m,n) = number of ways of distributing n distinguishable balls into m distinguishable bins of size 2 where empty bins are permitted (m &gt;= 1, 1 &lt;= n &lt;= 2m).
 * @author Gregory Morse
 */
public class A248844 extends BoundedBinOccupancyTriangle {

  /** Construct the sequence. */
  public A248844() {
    super(2);
  }
}
