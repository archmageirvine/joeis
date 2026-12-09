package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247389 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123456789)*.
 * (123456789)*.
 * @author Gregory Morse
 */
public class A247389 extends LambdaSequence {

  /** Construct the sequence. */
  public A247389() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 9));
  }
}
