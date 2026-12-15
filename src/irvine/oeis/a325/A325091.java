package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325091
 * @author Gregory Morse
 */
public class A325091 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325091() {
    super(true, p -> Long.bitCount(sum(p)) == 1);
  }
}
