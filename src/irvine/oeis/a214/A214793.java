package irvine.oeis.a214;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A214793 a(n)= smallest k&gt;=2 such that n divides Fibonacci(k-1)+13, or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A214793 extends LambdaSequence {

  /** Construct the sequence. */
  public A214793() {
    super(1, n -> FibonacciResidueCycle.firstHit(n, 13, 2));
  }
}
