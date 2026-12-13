package irvine.oeis.a214;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A214787 a(n) is the smallest k&gt;=2 such that n divides Fibonacci(k-1)+5, or zero if no such k exists.
 * @author Gregory Morse
 */
public class A214787 extends LambdaSequence {

  /** Construct the sequence. */
  public A214787() {
    super(1, n -> FibonacciResidueCycle.firstHit(n, 5, 2));
  }
}
