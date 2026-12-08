package irvine.oeis.a303;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A303300 Irregular triangle read by rows: T(n,k) is the number of partitions of n into k consecutive parts that differ by two, including the partition n, and the first element of column k is in row k^2.
 * differ by two, including the partition n, and the first element of column k is in row k^2.
 * @author Gregory Morse
 */
public class A303300 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A303300() {
    super(2, Row.INDICATORS);
  }
}
