package irvine.oeis.a116;

import irvine.oeis.PartitionEndpointProduct;

/**
 * A116902 Number of partitions of n into at least two parts such that the product of largest and smallest part exceeds n.
 * exceeds n.
 * @author Gregory Morse
 */
public class A116902 extends PartitionEndpointProduct {

  /** Construct the sequence. */
  public A116902() {
    super(1, Relation.LARGER);
  }
}
