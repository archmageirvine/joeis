package irvine.oeis.a379;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A379632 Irregular triangle read by rows in which row n lists the smallest parts of the partitions of n into consecutive parts (with the partitions ordered by increasing number of parts).
 * consecutive parts (with the partitions ordered by increasing number of parts).
 * @author Gregory Morse
 */
public class A379632 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A379632() {
    super(1, Row.MINIMA);
  }
}
