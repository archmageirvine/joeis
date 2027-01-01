package irvine.oeis.a357;

import irvine.oeis.a000.A000078;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A357452 Number of partitions of n into tetranacci numbers 1,2,4,8,15,29, ... (A000078).
 * @author Gregory Morse
 */
public class A357452 extends PartSizePartitions {

  /** Construct the sequence. */
  public A357452() {
    super(0, new A000078().skip(4));
  }
}
