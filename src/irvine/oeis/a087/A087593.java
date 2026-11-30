package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A087593 Define dd(n) = the number formed by concatenating the absolute difference of successive digits. Sequence contains primes p such that dd(p) is also prime. (Primes in which the number formed by successive digit difference is also a prime.).
 * @author Sean A. Irvine
 */
public class A087593 extends FilterSequence {

  /** Construct the sequence. */
  public A087593() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      Z v = Z.ZERO;
      for (int k = 1; k < s.length(); ++k) {
        v = v.multiply(10).add(Math.abs(s.charAt(k - 1) - s.charAt(k)));
      }
      return v.isProbablePrime();
    });
  }
}
