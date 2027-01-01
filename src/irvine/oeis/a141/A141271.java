package irvine.oeis.a141;

import irvine.oeis.a007.A007952;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A141271 Number of partitions of n into nonzero Mancala numbers (A007952).
 * @author Gregory Morse
 */
public class A141271 extends PartSizePartitions {

  /** Construct the sequence. */
  public A141271() {
    super(1, new A007952().skip(1));
  }
}
