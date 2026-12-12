package irvine.oeis.a204;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A204831 Numbers n whose divisors can be partitioned into four disjoint sets whose sums are all sigma(n)/4.
 * @author Gregory Morse
 */
public class A204831 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A204831() {
    super(1, n -> DivisorSetPartitions.layers(n, 4));
  }
}
