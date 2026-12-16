package irvine.oeis.a324;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A324587 Heinz numbers of integer partitions of n into distinct perfect squares (A033461).
 * @author Gregory Morse
 */
public class A324587 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A324587() {
    super(true, p -> distinct(p) && Arrays.stream(p).allMatch(v -> Z.valueOf(v).isSquare()));
  }
}
