package irvine.oeis.a367;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A367107 Numbers m not divisible by prime(bigomega(m)). Heinz numbers of integer partitions whose length is not a part (counted by A229816).
 * @author Gregory Morse
 */
public class A367107 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A367107() {
    super(false, p -> Arrays.stream(p).noneMatch(k -> k == p.length));
  }
}
