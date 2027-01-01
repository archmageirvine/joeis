package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001597;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A263717 Number of partitions of n into perfect odd powers (1 being excluded).
 * @author Gregory Morse
 */
public class A263717 extends PartSizePartitions {

  /** Construct the sequence. */
  public A263717() {
    super(1, new FilterSequence(1, new A001597().skip(), Z::isOdd));
  }
}
