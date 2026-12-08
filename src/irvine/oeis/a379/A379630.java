package irvine.oeis.a379;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A379630 Irregular triangle read by rows in which row n lists the smallest parts of the partitions of n into consecutive parts followed by the conjugate corresponding odd divisors of n in accordance with the theorem of correspondence described in the Comments lines.
 * consecutive parts followed by the conjugate corresponding odd divisors of n in accordance with the theorem of
 * correspondence described in the Comments lines.
 * @author Gregory Morse
 */
public class A379630 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A379630() {
    super(1, Row.MINIMA_AND_ODD_DIVISORS);
  }
}
