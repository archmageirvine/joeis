package irvine.oeis.a189;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A189767 Least number k such that the set of numbers {Fibonacci(i) mod n, i=0..k-1} contains all possible residues of Fibonacci(i) mod n.
 * @author Gregory Morse
 */
public class A189767 extends LambdaSequence {

  /** Construct the sequence. */
  public A189767() {
    super(1, FibonacciResidueCycle::prefixLength);
  }
}
