package irvine.oeis.a217;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A217520 Base-3 state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123...n)*.
 * (123...n)*.
 * @author Gregory Morse
 */
public class A217520 extends LambdaSequence {

  /** Construct the sequence. */
  public A217520() {
    super(2, n -> PeriodicWordStateComplexity.count(3, n));
  }
}
