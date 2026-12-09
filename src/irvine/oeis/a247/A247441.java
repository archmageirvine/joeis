package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247441 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...19)*.
 * (123...19)*.
 * @author Gregory Morse
 */
public class A247441 extends LambdaSequence {

  /** Construct the sequence. */
  public A247441() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 19));
  }
}
