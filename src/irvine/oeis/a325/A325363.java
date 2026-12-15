package irvine.oeis.a325;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A325363
 * @author Gregory Morse
 */
public class A325363 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325363() {
    super(true, p -> Arrays.stream(p).allMatch(v -> Z.valueOf(8L * v + 1).isSquare()));
  }
}
