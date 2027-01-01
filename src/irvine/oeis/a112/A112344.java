package irvine.oeis.a112;

import irvine.oeis.a001.A001597;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A112344 Number of partitions of n into perfect powers with each part &gt; 1.
 * @author Gregory Morse
 */
public class A112344 extends PartSizePartitions {

  /** Construct the sequence. */
  public A112344() {
    super(1, new A001597().skip(1));
  }
}
