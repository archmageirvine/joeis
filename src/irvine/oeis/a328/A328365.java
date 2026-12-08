package irvine.oeis.a328;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A328365 Irregular triangle read by rows, T(n,k), n &gt;= 1, k &gt;= 1, in which row n lists in reverse order the partitions of n into consecutive parts.
 * partitions of n into consecutive parts.
 * @author Gregory Morse
 */
public class A328365 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A328365() {
    super(1, Row.REVERSED_PARTS);
  }
}
