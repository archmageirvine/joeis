package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340788
 * @author Gregory Morse
 */
public class A340788 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340788() {
    super(false, p -> rank(p) < 0);
  }
}
