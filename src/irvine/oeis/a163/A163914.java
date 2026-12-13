package irvine.oeis.a163;

import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163914
 * @author Gregory Morse
 */
public class A163914 extends LambdaSequence {

  /** Construct the sequence. */
  public A163914() {
    super(0, n -> HilbertCycles.threes(Math.toIntExact(n)));
  }
}
