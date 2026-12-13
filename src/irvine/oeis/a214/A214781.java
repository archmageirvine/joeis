package irvine.oeis.a214;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A214781 a(n) = smallest k&gt;=2 such that n divides Fibonacci(k-1)+2.
 * @author Gregory Morse
 */
public class A214781 extends LambdaSequence {

  /** Construct the sequence. */
  public A214781() {
    super(1, n -> FibonacciResidueCycle.firstHit(n, 2, 2));
  }
}
