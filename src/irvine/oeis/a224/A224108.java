package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A224108 Numbers k such that tau(k) divides k, sigma(k) and phi(k).
 * @author Gregory Morse
 */
public class A224108 extends FilterSequence {

  /** Construct the sequence. */
  public A224108() {
    super(1, new A000027(), n -> {
      final Z tau = Functions.SIGMA0.z(n);
      return n.mod(tau).isZero() && Functions.PHI.z(n).mod(tau).isZero() && Functions.SIGMA1.z(n).mod(tau).isZero();
    });
  }
}
