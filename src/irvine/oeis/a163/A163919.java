package irvine.oeis.a163;

import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163919
 * @author Gregory Morse
 */
public class A163919 extends LambdaSequence {

  /** Construct the sequence. */
  public A163919() {
    super(0, n -> HilbertCycles.threes(Math.toIntExact(2 * n + 1)));
  }
}
