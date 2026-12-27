package irvine.oeis.a317;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A317080 Number of unlabeled connected antichains of multisets with multiset-join a multiset of size n.
 * @author Gregory Morse
 */
public class A317080 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A317080() {
    super(Mode.UNLABELED_JOIN);
  }
}
