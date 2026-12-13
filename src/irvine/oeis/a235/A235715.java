package irvine.oeis.a235;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A235715 a(n) = number of times (n-1) occurs in the fundamental period of Fibonacci numbers modulo n.
 * @author Gregory Morse
 */
public class A235715 extends LambdaSequence {

  /** Construct the sequence. */
  public A235715() {
    super(1, FibonacciResidueCycle::largestCount);
  }
}
