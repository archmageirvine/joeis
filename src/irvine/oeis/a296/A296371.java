package irvine.oeis.a296;

import irvine.oeis.a001.A001045;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A296371 Number of integer partitions of n using Jacobsthal numbers.
 * @author Gregory Morse
 */
public class A296371 extends PartSizePartitions {

  /** Construct the sequence. */
  public A296371() {
    super(0, new A001045().skip(2));
  }
}
