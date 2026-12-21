package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A340610 Numbers whose number of prime factors (A001222) divides their greatest prime index (A061395).
 * @author Gregory Morse
 */
public class A340610 extends FilterSequence {

  /** Construct the sequence. */
  public A340610() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.z(Functions.GPF.z(k)).mod(Functions.BIG_OMEGA.z(k)).isZero());
  }
}
