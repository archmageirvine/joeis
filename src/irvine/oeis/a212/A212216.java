package irvine.oeis.a212;

import irvine.oeis.partition.OrderedProductPartitions;

/**
 * A212216 Number of representations of n as a sum of products of distinct pairs of positive integers, n = Sum_{k=1..m} i_k*j_k with i_k&lt;=j_k, i_k&lt;=i_{k+1}, j_k&lt;=j_{k+1}, i_k*j_k&lt;i_{k+1}*j_{k+1}.
 * @author Gregory Morse
 */
public class A212216 extends OrderedProductPartitions {

  /** Construct the sequence. */
  public A212216() {
    super(1, Order.DISTINCT);
  }
}
