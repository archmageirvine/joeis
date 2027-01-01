package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A218006 Numbers n such that sigma(tau(phi(n))) = tau(phi(sigma(n))) = phi(sigma(tau(n))).
 * @author Gregory Morse
 */
public class A218006 extends FilterSequence {

  /** Construct the sequence. */
  public A218006() {
    super(1, new A000027(), k -> {
      final Z s = Functions.SIGMA1.z(Functions.SIGMA0.z(Functions.PHI.z(k)));
      return s.equals(Functions.SIGMA0.z(Functions.PHI.z(Functions.SIGMA1.z(k)))) && s.equals(Functions.PHI.z(Functions.SIGMA1.z(Functions.SIGMA0.z(k))));
    });
  }
}
