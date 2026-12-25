package irvine.oeis.a227;

import irvine.oeis.partition.OrderedPartitionPaths;

/**
 * A227607 Number of lattice paths from {10}^n to {0}^n using steps that decrement one component such that for each point (p_1,p_2,...,p_n) we have p_1&lt;=p_2&lt;=...&lt;=p_n.
 * @author Gregory Morse
 */
public class A227607 extends OrderedPartitionPaths {
  /** Construct the sequence. */
  public A227607() {
    super(10, true);
  }
}
