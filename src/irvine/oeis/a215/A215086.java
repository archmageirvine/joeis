package irvine.oeis.a215;

import irvine.oeis.partition.SolidTableaux;

/**
 * A215086 Number A(n,k) of solid standard Young tableaux of n cells and height &lt;= k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A215086 extends SolidTableaux {

  /** Construct the sequence. */
  public A215086() {
    super(0, -1, Mode.AT_MOST);
  }
}
