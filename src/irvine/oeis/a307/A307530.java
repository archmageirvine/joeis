package irvine.oeis.a307;

import irvine.math.z.PellConvergents;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A307530 Primes p for which the continued fraction expansion of sqrt(p) has a single 1 starting at second position.
 * @author Gregory Morse
 */
public class A307530 extends FilterSequence {

  /** Construct the sequence. */
  public A307530() {
    super(1, new A000040(), v -> {
      final PellConvergents cf = new PellConvergents(v.longValueExact());
      cf.step();
      return cf.step() == 1 && cf.step() != 1;
    });
  }
}
