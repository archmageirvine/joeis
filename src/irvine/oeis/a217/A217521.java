package irvine.oeis.a217;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A217521 Base-4 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A217521 extends LambdaSequence {

  /** Construct the sequence. */
  public A217521() {
    super(2, n -> PeriodicWordStateComplexity.count(4, n));
  }
}
