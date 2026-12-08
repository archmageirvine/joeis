package irvine.oeis.a352;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A352499 Irregular triangle read by rows: T(n,k) is the sum of all parts of the partition of n into consecutive parts that contains 2*k-1 parts, and the first element of the column k is in row A000384(k).
 * parts that contains 2*k-1 parts, and the first element of the column k is in row A000384(k).
 * @author Gregory Morse
 */
public class A352499 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A352499() {
    super(1, Row.ODD_TOTALS);
  }
}
