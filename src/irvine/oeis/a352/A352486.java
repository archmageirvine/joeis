package irvine.oeis.a352;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A352486 Heinz numbers of non-self-conjugate integer partitions.
 * @author Gregory Morse
 */
public class A352486 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A352486() {
    super(false, p -> p[0] != p.length || !Arrays.equals(p, dual(p)));
  }
}
