package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.LambdaSequence;

/**
 * A163911
 * @author Gregory Morse
 */
public class A163911 extends LambdaSequence {

  /** Construct the sequence. */
  public A163911() {
    super(0, n -> Z.valueOf(HilbertCycles.forest(Math.toIntExact(n)).maximum()));
  }
}
