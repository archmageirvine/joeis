package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247439 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...17)*.
 * (123...17)*.
 * @author Gregory Morse
 */
public class A247439 extends LambdaSequence {

  /** Construct the sequence. */
  public A247439() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 17));
  }
}
