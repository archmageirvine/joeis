package irvine.oeis.a374;

import irvine.oeis.FilterPositionSequence;

/**
 * A374050 Numbers k for which A328846(k) is odd, where A328846 is the second Fibonacci based variant of arithmetic derivative.
 * @author Gregory Morse
 */
public class A374050 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A374050() {
    super(0, new A374048(), 0);
  }
}
