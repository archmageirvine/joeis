package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247581 Base-20 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A247581 extends LambdaSequence {

  /** Construct the sequence. */
  public A247581() {
    super(2, n -> PeriodicWordStateComplexity.count(20, n));
  }
}
