package irvine.oeis.a229;

import irvine.math.z.RookWalkCounts;
import irvine.oeis.LambdaSequence;

/**
 * A229346 Number of lattice paths from {n}^n to {0}^n using steps that decrement one component or all components by the same positive integer.
 * @author Gregory Morse
 */
public class A229346 extends LambdaSequence {

  /** Construct the sequence. */
  public A229346() {
    super(0, n -> RookWalkCounts.count(Math.toIntExact(n), Math.toIntExact(n), true));
  }
}
