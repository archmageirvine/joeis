package irvine.oeis.a116;

import irvine.oeis.PartitionEndpointProduct;

/**
 * A116900 Number of partitions of n into at least two parts such that the product of largest and smallest part is equal to n.
 * equal to n.
 * @author Gregory Morse
 */
public class A116900 extends PartitionEndpointProduct {

  /** Construct the sequence. */
  public A116900() {
    super(0, Relation.EQUAL);
  }
}
