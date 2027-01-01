package irvine.oeis.a321;

import irvine.oeis.a024.A024619;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A321378 Number of integer partitions of n containing no 1's or prime powers.
 * @author Gregory Morse
 */
public class A321378 extends PartSizePartitions {

  /** Construct the sequence. */
  public A321378() {
    super(0, new A024619());
  }
}
