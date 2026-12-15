package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340931
 * @author Gregory Morse
 */
public class A340931 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340931() {
    super(false, p -> (sum(p) & p.length & 1) != 0);
  }
}
