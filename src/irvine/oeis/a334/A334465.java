package irvine.oeis.a334;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A334465 Irregular triangle read by rows: T(n,k) is the number of partitions of n into k consecutive parts that differ by 5, and the first element of column k is in the row that is the k-th heptagonal number (A000566).
 * differ by 5, and the first element of column k is in the row that is the k-th heptagonal number (A000566).
 * @author Gregory Morse
 */
public class A334465 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A334465() {
    super(5, Row.INDICATORS);
  }
}
