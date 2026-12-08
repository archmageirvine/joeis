package irvine.oeis.a379;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A379633 Irregular triangle read by rows in which row n lists the largest parts of the partitions of n into consecutive parts (with the partitions ordered by increasing number of parts).
 * consecutive parts (with the partitions ordered by increasing number of parts).
 * @author Gregory Morse
 */
public class A379633 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A379633() {
    super(1, Row.MAXIMA);
  }
}
