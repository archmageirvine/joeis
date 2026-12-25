package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325767 Heinz numbers of integer partitions covering an initial interval of positive integers and containing their own multiset of multiplicities (as a submultiset).
 * @author Gregory Morse
 */
public class A325767 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325767() {
    super(true, A325767::accept);
  }

  private static boolean accept(final int[] p) {
    if (p[0] > p.length) {
      return false;
    }
    final int[] counts = new int[p[0] + 1];
    for (final int v : p) {
      ++counts[v];
    }
    final int[] needed = new int[p.length + 1];
    for (int k = 1; k < counts.length; ++k) {
      if (counts[k] == 0) {
        return false;
      }
      ++needed[counts[k]];
    }
    for (int k = 1; k < needed.length; ++k) {
      if (needed[k] > (k < counts.length ? counts[k] : 0)) {
        return false;
      }
    }
    return true;
  }
}
