package irvine.oeis.a379;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A379631 Irregular triangle read by rows: T(n,m), n &gt;= 1, m &gt;= 1, in which row n lists the largest parts of the partitions of n into consecutive parts followed by the conjugate corresponding odd divisors of n in accordance with the theorem described in A379630.
 * the partitions of n into consecutive parts followed by the conjugate corresponding odd divisors of n in
 * accordance with the theorem described in A379630.
 * @author Gregory Morse
 */
public class A379631 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A379631() {
    super(1, Row.MAXIMA_AND_ODD_DIVISORS);
  }
}
