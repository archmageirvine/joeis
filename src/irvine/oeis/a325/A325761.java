package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325761
 * @author Gregory Morse
 */
public class A325761 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325761() {
    super(true, p -> contains(p, p.length));
  }
}
