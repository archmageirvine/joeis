package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325038
 * @author Gregory Morse
 */
public class A325038 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325038() {
    super(false, p -> product(p) < sum(p));
  }
}
