package irvine.oeis.a324;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A324588 Heinz numbers of integer partitions of n into perfect squares (A001156).
 * @author Gregory Morse
 */
public class A324588 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A324588() {
    super(true, p -> Arrays.stream(p).allMatch(v -> Z.valueOf(v).isSquare()));
  }
}
