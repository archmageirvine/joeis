package irvine.oeis.a348;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A348550
 * @author Gregory Morse
 */
public class A348550 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A348550() {
    super(true, p -> p.length == 2 * sum(p) / 3);
  }
}
