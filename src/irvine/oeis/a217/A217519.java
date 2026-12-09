package irvine.oeis.a217;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A217519 Base-2 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A217519 extends LambdaSequence {

  /** Construct the sequence. */
  public A217519() {
    super(2, n -> PeriodicWordStateComplexity.count(2, n));
  }
}
