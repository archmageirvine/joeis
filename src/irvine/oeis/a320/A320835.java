package irvine.oeis.a320;

import irvine.oeis.MultisetPartitions;

/**
 * A320835 a(n) = Sum (-1)^k where the sum is over all multiset partitions of a multiset whose multiplicities are the prime indices of n and k is the number of parts, or factorizations of A181821(n).
 * @author Gregory Morse
 */
public class A320835 extends MultisetPartitions {

  /** Construct the sequence. */
  public A320835() {
    super(Part.ANY, Weight.SIGNED, false);
  }
}
