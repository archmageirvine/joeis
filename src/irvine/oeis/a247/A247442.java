package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247442 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...20)*.
 * (123...20)*.
 * @author Gregory Morse
 */
public class A247442 extends LambdaSequence {

  /** Construct the sequence. */
  public A247442() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 20));
  }
}
