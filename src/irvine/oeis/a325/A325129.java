package irvine.oeis.a325;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A325129 Heinz numbers of integer partitions into nonsquares (A087153).
 * @author Gregory Morse
 */
public class A325129 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325129() {
    super(true, p -> Arrays.stream(p).noneMatch(v -> Z.valueOf(v).isSquare()));
  }
}
