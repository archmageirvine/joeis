package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340602
 * @author Gregory Morse
 */
public class A340602 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340602() {
    super(true, p -> (rank(p) & 1) == 0);
  }
}
