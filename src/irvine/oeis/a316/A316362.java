package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316362 Heinz numbers of strict integer partitions such that not every distinct subset has a different average.
 * @author Gregory Morse
 */
public class A316362 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316362() {
    super(false, p -> {
      for (int k = 1; k < p.length; ++k) {
        if (p[k] == p[k - 1]) {
          return false;
        }
      }
      return !A316313.distinctAverages(p);
    });
  }
}
