package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A245590 Primes p such that p^2 + 6 is a semiprime.
 * @author Gregory Morse
 */
public class A245590 extends FilterSequence {

  /** Construct the sequence. */
  public A245590() {
    super(1, new A000040(), n -> Functions.BIG_OMEGA.z(n.pow(2).add(6)).equals(Z.valueOf(2)));
  }
}
