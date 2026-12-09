package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247566 Base-5 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A247566 extends LambdaSequence {

  /** Construct the sequence. */
  public A247566() {
    super(2, n -> PeriodicWordStateComplexity.count(5, n));
  }
}
