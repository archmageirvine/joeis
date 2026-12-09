package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247388 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (12345678)*.
 * (12345678)*.
 * @author Gregory Morse
 */
public class A247388 extends LambdaSequence {

  /** Construct the sequence. */
  public A247388() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 8));
  }
}
