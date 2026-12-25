package irvine.oeis.a212;

import irvine.oeis.partition.OrderedProductPartitions;

/**
 * A212217 Number of representations of n as a sum of products of distinct pairs of positive integers &gt;=2, n = Sum_{k=1..m} i_k*j_k with 2&lt;=i_k&lt;=j_k, i_k&lt;=i_{k+1}, j_k&lt;=j_{k+1}, i_k*j_k&lt;i_{k+1}*j_{k+1}.
 * @author Gregory Morse
 */
public class A212217 extends OrderedProductPartitions {

  /** Construct the sequence. */
  public A212217() {
    super(2, Order.DISTINCT);
  }
}
