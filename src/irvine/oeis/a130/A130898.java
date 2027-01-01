package irvine.oeis.a130;

import irvine.oeis.a007.A007279;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A130898 Number of partitions of n into "number of partitions of n into partition numbers" numbers.
 * @author Gregory Morse
 */
public class A130898 extends PartSizePartitions {

  /** Construct the sequence. */
  public A130898() {
    super(1, new A007279().skip(1));
  }
}
