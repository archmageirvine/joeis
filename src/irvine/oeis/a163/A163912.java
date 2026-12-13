package irvine.oeis.a163;

import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163912 Least common multiple of all cycle sizes in range [A000302(n-1)..A024036(n)] of permutation A163355/A163356.
 * @author Gregory Morse
 */
public class A163912 extends LambdaSequence {

  /** Construct the sequence. */
  public A163912() {
    super(0, n -> HilbertCycles.forest(Math.toIntExact(n)).order());
  }
}
