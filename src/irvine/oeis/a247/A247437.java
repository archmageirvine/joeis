package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247437 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...15)*.
 * (123...15)*.
 * @author Gregory Morse
 */
public class A247437 extends LambdaSequence {

  /** Construct the sequence. */
  public A247437() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 15));
  }
}
