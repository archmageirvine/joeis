package irvine.oeis.a330;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a318.A318284;

/**
 * A330993 Numbers k such that a multiset whose multiplicities are the prime indices of k has a prime number of multiset partitions.
 * @author Gregory Morse
 */
public class A330993 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A330993() {
    super(1, new A318284(), k -> k.isProbablePrime());
  }
}
