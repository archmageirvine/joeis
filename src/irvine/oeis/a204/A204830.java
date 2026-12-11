package irvine.oeis.a204;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A204830 Numbers k whose divisors can be partitioned into three disjoint sets whose sums are all sigma(k)/3.
 * @author Gregory Morse
 */
public class A204830 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A204830() {
    super(1, n -> DivisorSetPartitions.layers(n, 3));
  }
}
