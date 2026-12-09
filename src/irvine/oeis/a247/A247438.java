package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247438 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...16)*.
 * (123...16)*.
 * @author Gregory Morse
 */
public class A247438 extends LambdaSequence {

  /** Construct the sequence. */
  public A247438() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 16));
  }
}
