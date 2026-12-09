package irvine.oeis.a262;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A262048 Irregular triangle read by rows: T(n, k) = A262045(n, k) * A237593(n, k), n &gt;= 1, 1 &lt;= k &lt;= 2 * A003056(n).
 * A003056(n).
 * @author Gregory Morse
 */
public class A262048 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A262048() {
    super(Mode.RECTANGLES);
  }
}
