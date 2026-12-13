package irvine.oeis.a214;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A214783 a(n) = smallest k such that n divides Fibonacci(k-1)+3.
 * @author Gregory Morse
 */
public class A214783 extends LambdaSequence {

  /** Construct the sequence. */
  public A214783() {
    super(1, n -> FibonacciResidueCycle.firstHit(n, 3, 1));
  }
}
