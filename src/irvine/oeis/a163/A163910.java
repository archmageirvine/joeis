package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163910
 * @author Gregory Morse
 */
public class A163910 extends LambdaSequence {

  /** Construct the sequence. */
  public A163910() {
    super(0, n -> Z.valueOf(HilbertCycles.forest(Math.toIntExact(n)).count()));
  }
}
