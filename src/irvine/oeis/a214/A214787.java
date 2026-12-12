package irvine.oeis.a214;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A214787
 * @author Gregory Morse
 */
public class A214787 extends LambdaSequence {

  /** Construct the sequence. */
  public A214787() {
    super(1, n -> FibonacciResidueCycle.firstHit(n, 5, 2));
  }
}
