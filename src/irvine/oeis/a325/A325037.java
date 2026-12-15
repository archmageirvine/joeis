package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325037
 * @author Gregory Morse
 */
public class A325037 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325037() {
    super(true, p -> product(p) > sum(p));
  }
}
