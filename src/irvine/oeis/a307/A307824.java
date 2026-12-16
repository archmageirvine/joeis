package irvine.oeis.a307;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A307824 Heinz numbers of integer partitions whose augmented differences are all equal.
 * @author Gregory Morse
 */
public class A307824 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A307824() {
    super(true, p -> Arrays.stream(augmented(p)).distinct().count() == 1);
  }
}
