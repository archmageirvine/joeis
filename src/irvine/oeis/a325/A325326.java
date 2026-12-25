package irvine.oeis.a325;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325326 Heinz numbers of integer partitions covering an initial interval of positive integers with distinct multiplicities.
 * @author Gregory Morse
 */
public class A325326 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325326() {
    super(true, A325326::accept);
  }

  private static boolean accept(final int[] p) {
    final Set<Integer> multiplicities = new HashSet<>();
    int expected = p[0];
    for (int k = 0; k < p.length;) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      if (p[k] != expected-- || !multiplicities.add(j - k)) {
        return false;
      }
      k = j;
    }
    return expected == 0;
  }
}
