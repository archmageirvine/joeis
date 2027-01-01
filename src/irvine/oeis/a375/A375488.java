package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A375488 Numbers k such that k^(sigma(k) - k) == k (mod sigma(k)), where sigma = A000203.
 * @author Gregory Morse
 */
public class A375488 extends FilterSequence {

  /** Construct the sequence. */
  public A375488() {
    super(1, new A000027(), n -> {
      final Z sigma = Functions.SIGMA1.z(n);
      final Z s = sigma.subtract(n);
      return n.isOne() || n.modPow(s, sigma).equals(n);
    });
  }
}
