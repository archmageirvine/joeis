package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247571 Base-10 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A247571 extends LambdaSequence {

  /** Construct the sequence. */
  public A247571() {
    super(2, n -> PeriodicWordStateComplexity.count(10, n));
  }
}
