package irvine.oeis.a342;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A342524
 * @author Gregory Morse
 */
public class A342524 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342524() {
    super(true, p -> ratios(p, 1, true));
  }
}
