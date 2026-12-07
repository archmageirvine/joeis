package irvine.oeis.a382;

import irvine.oeis.FilterPositionSequence;

/**
 * A382943 Numbers k such that A382883(k) = 0.
 * @author Gregory Morse
 */
public class A382943 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382943() {
    super(1, 1, new A382883(), 0);
  }
}
