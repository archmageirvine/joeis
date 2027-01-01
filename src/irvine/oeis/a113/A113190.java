package irvine.oeis.a113;

import irvine.oeis.FilterPositionSequence;

/**
 * A113190 Numbers n such that Fibonacci(n)-Fibonacci(i) is composite for all i=0..n-3.
 * @author Gregory Morse
 */
public class A113190 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A113190() {
    super(1, 3, new A113189(), 0);
  }
}
