package irvine.oeis.a352;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A352826
 * @author Gregory Morse
 */
public class A352826 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A352826() {
    super(true, p -> !fixed(p));
  }
}
