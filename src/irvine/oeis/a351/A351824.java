package irvine.oeis.a351;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A351824 Irregular triangle read by rows: T(n,k) is the number of partitions of n into 2*k-1 consecutive parts, n &gt;= 1, k &gt;= 1. Column k lists 1's interleaved with 2*k-2 zeros, and the first element of column k is in row A000384(k).
 * &gt;= 1, k &gt;= 1. Column k lists 1's interleaved with 2*k-2 zeros, and the first element of column k is in row
 * A000384(k).
 * @author Gregory Morse
 */
public class A351824 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A351824() {
    super(1, Row.ODD_INDICATORS);
  }
}
