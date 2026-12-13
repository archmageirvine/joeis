package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163890 Orbit size of n in permutation A163355.
 * @author Gregory Morse
 */
public class A163890 extends LambdaSequence {

  /** Construct the sequence. */
  public A163890() {
    super(0, n -> Z.valueOf(HilbertCycles.length(n)));
  }
}
