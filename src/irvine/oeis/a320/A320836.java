package irvine.oeis.a320;

import irvine.oeis.MultisetPartitions;

/**
 * A320836 a(n) = Sum (-1)^k where the sum is over all strict multiset partitions of a multiset whose multiplicities are the prime indices of n and k is the number of parts, or strict factorizations of A181821(n).
 * @author Gregory Morse
 */
public class A320836 extends MultisetPartitions {

  /** Construct the sequence. */
  public A320836() {
    super(Part.ANY, Weight.SIGNED_STRICT, false);
  }
}
