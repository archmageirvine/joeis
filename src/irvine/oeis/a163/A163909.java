package irvine.oeis.a163;

import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163909 a(n) = A163914(2n).
 * @author Gregory Morse
 */
public class A163909 extends LambdaSequence {

  /** Construct the sequence. */
  public A163909() {
    super(0, n -> HilbertCycles.threes(Math.toIntExact(2 * n)));
  }
}
