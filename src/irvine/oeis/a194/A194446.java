package irvine.oeis.a194;

import irvine.oeis.triangle.ModularPartitionRegions;

/**
 * A194446 Number of parts in the n-th region of the set of partitions of j, if 1&lt;=n&lt;=A000041(j).
 * @author Gregory Morse
 */
public class A194446 extends ModularPartitionRegions {

  /** Construct the sequence. */
  public A194446() {
    super(Statistic.LENGTH);
  }
}
