package irvine.oeis.a353;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A353316
 * @author Gregory Morse
 */
public class A353316 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A353316() {
    super(false, p -> fixed(p) && !fixed(dual(p)));
  }
}
