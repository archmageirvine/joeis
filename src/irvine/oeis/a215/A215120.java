package irvine.oeis.a215;

import irvine.oeis.partition.SolidTableaux;

/**
 * A215120 Number T(n,k) of solid standard Young tableaux of n cells and height &gt;= k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A215120 extends SolidTableaux {

  /** Construct the sequence. */
  public A215120() {
    super(0, -1, Mode.AT_LEAST);
  }
}
