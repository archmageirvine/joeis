package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247567 Base-6 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A247567 extends LambdaSequence {

  /** Construct the sequence. */
  public A247567() {
    super(2, n -> PeriodicWordStateComplexity.count(6, n));
  }
}
