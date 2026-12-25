package irvine.oeis.a227;

import irvine.oeis.partition.OrderedPartitionPaths;

/**
 * A227601 Number of lattice paths from {n}^10 to {0}^10 using steps that decrement one component such that for each point (p_1,p_2,...,p_10) we have p_1&lt;=p_2&lt;=...&lt;=p_10.
 * @author Gregory Morse
 */
public class A227601 extends OrderedPartitionPaths {
  /** Construct the sequence. */
  public A227601() {
    super(10, false);
  }
}
