package irvine.oeis.a383;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A383512 Heinz numbers of conjugate Wilf partitions.
 * @author Gregory Morse
 */
public class A383512 extends HeinzPartitionSequence {

  static boolean conjugateWilf(final int[] p) {
    return distinct(Arrays.stream(differences(p, true)).filter(v -> v != 0).toArray());
  }

  /** Construct the sequence. */
  public A383512() {
    super(true, p -> conjugateWilf(p));
  }
}
