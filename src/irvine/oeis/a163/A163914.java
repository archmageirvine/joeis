package irvine.oeis.a163;

import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163914 Number of 3-cycles in range [A000302(n-1)..A024036(n)] of permutation A163355/A163356.
 * @author Gregory Morse
 */
public class A163914 extends LambdaSequence {

  /** Construct the sequence. */
  public A163914() {
    super(0, n -> HilbertCycles.threes(Math.toIntExact(n)));
  }
}
