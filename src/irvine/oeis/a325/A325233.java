package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325233
 * @author Gregory Morse
 */
public class A325233 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325233() {
    super(false, p -> rank(p) == 1);
  }
}
