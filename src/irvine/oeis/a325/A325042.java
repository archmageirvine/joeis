package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325042
 * @author Gregory Morse
 */
public class A325042 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325042() {
    super(false, p -> product(p) + 1 == sum(p));
  }
}
