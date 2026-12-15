package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325234
 * @author Gregory Morse
 */
public class A325234 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325234() {
    super(false, p -> rank(p) == -1);
  }
}
