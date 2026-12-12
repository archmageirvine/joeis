package irvine.oeis.a213;

import irvine.oeis.FibonacciResidueCycle;
import irvine.oeis.LambdaSequence;

/**
 * A213277
 * @author Gregory Morse
 */
public class A213277 extends LambdaSequence {

  /** Construct the sequence. */
  public A213277() {
    super(2, FibonacciResidueCycle::fixedResidueGapCycle);
  }
}
