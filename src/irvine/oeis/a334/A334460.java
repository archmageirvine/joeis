package irvine.oeis.a334;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A334460 Irregular triangle read by rows: T(n,k) is the number of partitions of n into k consecutive parts that differ by 4, and the first element of column k is in the row that is the k-th hexagonal number (A000384).
 * differ by 4, and the first element of column k is in the row that is the k-th hexagonal number (A000384).
 * @author Gregory Morse
 */
public class A334460 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A334460() {
    super(4, Row.INDICATORS);
  }
}
