package irvine.oeis.a214;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A214793
 * @author Gregory Morse
 */
public class A214793 extends LambdaSequence {

  /** Construct the sequence. */
  public A214793() {
    super(1, n -> FibonacciResidueCycle.firstHit(n, 13, 2));
  }
}
