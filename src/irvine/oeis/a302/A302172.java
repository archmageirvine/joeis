package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302172 Distance from sigma(n) to nearest multiple of phi(n).
 * @author Gregory Morse
 */
public class A302172 extends LambdaSequence {

  /** Construct the sequence. */
  public A302172() {
    super(1, n -> {
      final Z phi = Functions.PHI.z(n);
      final Z r = Functions.SIGMA1.z(n).mod(phi);
      return r.min(phi.subtract(r));
    });
  }
}
