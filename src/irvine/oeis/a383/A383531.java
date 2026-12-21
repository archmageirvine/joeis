package irvine.oeis.a383;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A383531 Heinz numbers of integer partitions that do not have distinct multiplicities (Wilf) or distinct nonzero 0-appended differences (conjugate Wilf).
 * @author Gregory Morse
 */
public class A383531 extends HeinzPartitionSequence {

  static boolean wilf(final int[] p) {
    final Set<Integer> seen = new HashSet<>();
    int i = 0;
    while (i < p.length) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      if (!seen.add(i - start)) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A383531() {
    super(false, p -> !wilf(p) && !A383512.conjugateWilf(p));
  }
}
