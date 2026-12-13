package irvine.oeis.a111;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A111419
 * @author Gregory Morse
 */
public class A111419 extends LambdaSequence {

  /** Construct the sequence. */
  public A111419() {
    super(1, FibonacciResidueCycle::returnDistance);
  }
}
