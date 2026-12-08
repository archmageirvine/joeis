package irvine.oeis.a334;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A334946 Irregular triangle read by rows: T(n,k) is the number of partitions of n into k consecutive parts that differ by 6, and the first element of column k is in the row that is the k-th octagonal number (A000567).
 * differ by 6, and the first element of column k is in the row that is the k-th octagonal number (A000567).
 * @author Gregory Morse
 */
public class A334946 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A334946() {
    super(6, Row.INDICATORS);
  }
}
