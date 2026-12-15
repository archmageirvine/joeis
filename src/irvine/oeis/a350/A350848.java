package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350848
 * @author Gregory Morse
 */
public class A350848 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350848() {
    super(true, p -> evenDual(p) == alternating(p));
  }
}
