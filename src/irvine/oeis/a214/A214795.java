package irvine.oeis.a214;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A214795 a(n) is the smallest k&gt;=2 such that n divides Fibonacci(k-1)+21.
 * @author Gregory Morse
 */
public class A214795 extends LambdaSequence {

  /** Construct the sequence. */
  public A214795() {
    super(1, n -> FibonacciResidueCycle.firstHit(n, 21, 2));
  }
}
