package irvine.oeis.a374;

import irvine.oeis.FilterPositionSequence;

/**
 * A374038 Numbers k such that A328845(k) and A328846(k) are not both even, where A328845 and A328846 are the first and second Fibonacci-based variants of the arithmetic derivative.
 * @author Gregory Morse
 */
public class A374038 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A374038() {
    super(0, new A374036(), 0);
  }
}
