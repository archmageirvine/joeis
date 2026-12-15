package irvine.oeis.a353;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A353317
 * @author Gregory Morse
 */
public class A353317 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A353317() {
    super(false, p -> fixed(p) && fixed(dual(p)));
  }
}
