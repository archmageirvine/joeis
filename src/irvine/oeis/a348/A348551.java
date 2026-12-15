package irvine.oeis.a348;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A348551
 * @author Gregory Morse
 */
public class A348551 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A348551() {
    super(true, p -> sum(p) % p.length != 0);
  }
}
