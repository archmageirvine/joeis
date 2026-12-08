package irvine.oeis.a299;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A299765 Irregular triangle read by rows, T(n,k), n &gt;= 1, k &gt;= 1, in which row n lists the partitions of n into consecutive parts, with the partitions ordered by increasing number of parts.
 * into consecutive parts, with the partitions ordered by increasing number of parts.
 * @author Gregory Morse
 */
public class A299765 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A299765() {
    super(1, Row.PARTS);
  }
}
