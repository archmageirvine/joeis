package irvine.oeis.a330;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A330887 Irregular triangle read by rows: T(n,k) is the number of partitions of n into k consecutive parts that differ by 3, n &gt;= 1, k &gt;= 1, and the first element of column k is in the row that is the k-th pentagonal number (A000326).
 * differ by 3, n &gt;= 1, k &gt;= 1, and the first element of column k is in the row that is the k-th pentagonal
 * number (A000326).
 * @author Gregory Morse
 */
public class A330887 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A330887() {
    super(3, Row.INDICATORS);
  }
}
