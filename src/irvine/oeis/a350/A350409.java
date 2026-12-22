package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A350409 Primes p such that 2*p+1 has exactly three prime factors (not necessarily distinct).
 * @author Gregory Morse
 */
public class A350409 extends FilterSequence {

  /** Construct the sequence. */
  public A350409() {
    super(1, new A000040(), n -> Functions.BIG_OMEGA.z(n.multiply(2).add(1)).equals(Z.valueOf(3)));
  }
}
