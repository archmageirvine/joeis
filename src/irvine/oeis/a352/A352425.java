package irvine.oeis.a352;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A352425 Irregular triangle read by rows in which row n lists the partitions of n into an odd number of consecutive parts.
 * consecutive parts.
 * @author Gregory Morse
 */
public class A352425 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A352425() {
    super(1, Row.ODD_PARTS);
  }
}
