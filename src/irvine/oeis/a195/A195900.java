package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A195900 Numbers k for which sigma(k) = 2 mod 4 and omega(sigma(k)/2) &lt; omega(k).
 * @author Gregory Morse
 */
public class A195900 extends FilterSequence {

  /** Construct the sequence. */
  public A195900() {
    super(1, new A000027(), n -> {
      final Z s = Functions.SIGMA.z(n);
      return s.mod(4) == 2 && Functions.OMEGA.i(s.divide2()) < Functions.OMEGA.i(n);
    });
  }
}
