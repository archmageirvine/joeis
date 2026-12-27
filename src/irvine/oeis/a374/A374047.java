package irvine.oeis.a374;

import irvine.oeis.FilterPositionSequence;

/**
 * A374047 Numbers k for which A328845(k) is odd, where A328845 is the first Fibonacci based variant of arithmetic derivative.
 * @author Gregory Morse
 */
public class A374047 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A374047() {
    super(0, new A374045(), 0);
  }
}
