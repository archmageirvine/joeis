package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325327 Heinz numbers of multiples of triangular partitions, or finite arithmetic progressions with offset 0.
 * @author Gregory Morse
 */
public class A325327 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325327() {
    super(true, p -> Arrays.stream(differences(p, true)).distinct().count() == 1);
  }
}
