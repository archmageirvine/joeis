package irvine.oeis.a352;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A352827
 * @author Gregory Morse
 */
public class A352827 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A352827() {
    super(false, p -> fixed(p));
  }
}
