package irvine.oeis.a130;

import irvine.oeis.partition.PartSizePartitions;

/**
 * A130900 Number of partitions of n into {number of partitions of n into "number of partitions of n into 'number of partitions of n into partition numbers' numbers" numbers} numbers.
 * @author Gregory Morse
 */
public class A130900 extends PartSizePartitions {

  /** Construct the sequence. */
  public A130900() {
    super(1, new A130899());
  }
}
