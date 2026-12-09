package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247440 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...18)*.
 * (123...18)*.
 * @author Gregory Morse
 */
public class A247440 extends LambdaSequence {

  /** Construct the sequence. */
  public A247440() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 18));
  }
}
