package irvine.oeis.a350;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350841 Heinz numbers of integer partitions with a difference &lt; -1 and a conjugate difference &lt; -1.
 * @author Gregory Morse
 */
public class A350841 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350841() {
    super(false, p -> Arrays.stream(differences(p, false)).min().orElse(0) < -1 && Arrays.stream(differences(dual(p), false)).min().orElse(0) < -1);
  }
}
