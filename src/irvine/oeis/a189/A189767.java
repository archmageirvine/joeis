package irvine.oeis.a189;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A189767
 * @author Gregory Morse
 */
public class A189767 extends LambdaSequence {

  /** Construct the sequence. */
  public A189767() {
    super(1, FibonacciResidueCycle::prefixLength);
  }
}
