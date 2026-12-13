package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163911 Maximum cycle size in range [A000302(n-1)..A024036(n)] of permutation A163355/A163356.
 * @author Gregory Morse
 */
public class A163911 extends LambdaSequence {

  /** Construct the sequence. */
  public A163911() {
    super(0, n -> Z.valueOf(HilbertCycles.forest(Math.toIntExact(n)).maximum()));
  }
}
