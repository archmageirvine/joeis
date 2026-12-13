package irvine.oeis.a384;

import irvine.math.zi.GaussianUnits;
import irvine.math.zi.Zi;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002145;

/**
 * A384948 Primes p == 3 (mod 4) such that 5 is a primitive root of integers modulo p, but 2+-i are not primitive roots of Gaussian integers modulo p.
 * @author Gregory Morse
 */
public class A384948 extends FilterSequence {

  /** Construct the sequence. */
  public A384948() {
    super(1, new A002145(), p -> GaussianUnits.order(new Zi(5), p).equals(p.subtract(1)) && !GaussianUnits.order(new Zi(2, 1), p).equals(p.square().subtract(1)));
  }
}
