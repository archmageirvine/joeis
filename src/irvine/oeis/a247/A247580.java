package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247580 Base-19 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A247580 extends LambdaSequence {

  /** Construct the sequence. */
  public A247580() {
    super(2, n -> PeriodicWordStateComplexity.count(19, n));
  }
}
