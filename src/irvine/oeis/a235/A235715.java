package irvine.oeis.a235;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A235715
 * @author Gregory Morse
 */
public class A235715 extends LambdaSequence {

  /** Construct the sequence. */
  public A235715() {
    super(1, FibonacciResidueCycle::largestCount);
  }
}
