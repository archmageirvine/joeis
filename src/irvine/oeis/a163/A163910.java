package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163910 Number of cycles in range [A000302(n-1)..A024036(n)] of permutation A163355/A163356.
 * @author Gregory Morse
 */
public class A163910 extends LambdaSequence {

  /** Construct the sequence. */
  public A163910() {
    super(0, n -> Z.valueOf(HilbertCycles.forest(Math.toIntExact(n)).count()));
  }
}
