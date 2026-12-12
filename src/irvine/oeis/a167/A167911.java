package irvine.oeis.a167;

import irvine.oeis.DifferenceSequence;

/**
 * A167911 Differences between consecutive non-single (or nonisolated) numbers A167707.
 * @author Gregory Morse
 */
public class A167911 extends DifferenceSequence {

  /** Construct the sequence. */
  public A167911() {
    super(1, new A167707());
  }
}
