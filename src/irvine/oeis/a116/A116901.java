package irvine.oeis.a116;

import irvine.oeis.PartitionEndpointProduct;

/**
 * A116901 Number of partitions of n into at least two parts such that the product of largest and smallest part does not exceed n.
 * not exceed n.
 * @author Gregory Morse
 */
public class A116901 extends PartitionEndpointProduct {

  /** Construct the sequence. */
  public A116901() {
    super(0, Relation.AT_MOST);
  }
}
