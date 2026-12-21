package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325328 Heinz numbers of finite arithmetic progressions (integer partitions with equal differences).
 * @author Gregory Morse
 */
public class A325328 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325328() {
    super(true, p -> Arrays.stream(differences(p, false)).distinct().count() <= 1);
  }
}
