package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325706 Heinz numbers of integer partitions containing all of their distinct multiplicities.
 * @author Gregory Morse
 */
public class A325706 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325706() {
    super(true, p -> Arrays.stream(p).allMatch(v -> contains(p, Arrays.stream(p).filter(k -> k == v).count())));
  }
}
