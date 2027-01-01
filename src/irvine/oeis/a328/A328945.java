package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A328945 Numbers m that are neither arithmetic (A003601) nor harmonic (A001599).
 * @author Gregory Morse
 */
public class A328945 extends FilterSequence {

  /** Construct the sequence. */
  public A328945() {
    super(1, new A000027(), k -> {
      final Z tau = Functions.SIGMA0.z(k);
      final Z sigma = Functions.SIGMA1.z(k);
      return !sigma.mod(tau).isZero() && !tau.multiply(k).mod(sigma).isZero();
    });
  }
}
