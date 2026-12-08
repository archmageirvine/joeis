package irvine.oeis.a362;

import irvine.oeis.FilterPositionSequence;

/**
 * A362664 Numbers k with exactly two solutions x to the equation iphi(x) = k, where iphi is the infinitary totient function A091732.
 * function A091732.
 * @author Gregory Morse
 */
public class A362664 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A362664() {
    super(1, 1, new A362485(), 2);
  }
}
