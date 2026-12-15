package irvine.oeis.a342;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A342523
 * @author Gregory Morse
 */
public class A342523 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342523() {
    super(true, p -> ratios(p, 1, false));
  }
}
