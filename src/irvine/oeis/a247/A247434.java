package irvine.oeis.a247;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PeriodicWordStateComplexity;

/**
 * A247434 Base-n state complexity of partitioned deterministic finite automaton (PDFA) for the periodic sequence (123.....12)*.
 * (123.....12)*.
 * @author Gregory Morse
 */
public class A247434 extends LambdaSequence {

  /** Construct the sequence. */
  public A247434() {
    super(2, n -> PeriodicWordStateComplexity.count(n, 12));
  }
}
