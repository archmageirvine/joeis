package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325131
 * @author Gregory Morse
 */
public class A325131 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325131() {
    super(true, p -> Arrays.stream(p).noneMatch(v -> contains(p, Arrays.stream(p).filter(k -> k == v).count())));
  }
}
