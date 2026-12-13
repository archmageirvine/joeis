package irvine.oeis.a111;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A111419 a(n) is the smallest positive integer for which Fibonacci(n + a(n)) == Fibonacci(n) (mod n).
 * @author Gregory Morse
 */
public class A111419 extends LambdaSequence {

  /** Construct the sequence. */
  public A111419() {
    super(1, FibonacciResidueCycle::returnDistance);
  }
}
