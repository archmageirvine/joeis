package irvine.oeis.a163;

import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163912
 * @author Gregory Morse
 */
public class A163912 extends LambdaSequence {

  /** Construct the sequence. */
  public A163912() {
    super(0, n -> HilbertCycles.forest(Math.toIntExact(n)).order());
  }
}
