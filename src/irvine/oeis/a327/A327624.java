package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A327624 Numbers m such that sigma(m)*phi(m) is a square but sigma(m)/phi(m) is not an integer.
 * @author Gregory Morse
 */
public class A327624 extends FilterSequence {

  /** Construct the sequence. */
  public A327624() {
    super(1, new A000027(), n -> {
      final Z phi = Functions.PHI.z(n);
      final Z sigma = Functions.SIGMA1.z(n);
      return !sigma.mod(phi).isZero() && sigma.multiply(phi).isSquare();
    });
  }
}
