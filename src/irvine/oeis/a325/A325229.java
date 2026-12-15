package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325229
 * @author Gregory Morse
 */
public class A325229 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325229() {
    super(false, p -> Math.min(p[0], p.length) == 2);
  }
}
