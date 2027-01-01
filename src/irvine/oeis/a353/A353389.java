package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a181.A181819;

/**
 * A353389 Create the sequence of all positive integers &gt; 1 that are prime or whose prime shadow (A181819) is a divisor that is already in the sequence. Then remove all the primes.
 * @author Gregory Morse
 */
public class A353389 extends FilterNumberSequence {

  private static final A181819 SHADOW = new A181819();

  private static boolean accept(final Z n) {
    final Z s = SHADOW.a(n);
    return n.mod(s).isZero() && (s.isProbablePrime() || accept(s));
  }

  /** Construct the sequence. */
  public A353389() {
    super(1, 4, n -> !Z.valueOf(n).isProbablePrime() && accept(Z.valueOf(n)));
  }
}
