package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A087594 Define dd(n) = the number formed by concatenating the absolute difference of successive digits. Sequence contains primes p such that dd(p)=q is a prime, dd(q) is also a prime = r and so on until a single-digit prime (2,3,5,7) arises. (Primes in which the number formed by successive digit differences are primes at every step until a single-digit prime is obtained.).
 * @author Sean A. Irvine
 */
public class A087594 extends FilterSequence {

  private static Z dd(final Z p) {
    final String s = p.toString();
    Z v = Z.ZERO;
    for (int k = 1; k < s.length(); ++k) {
      v = v.multiply(10).add(Math.abs(s.charAt(k - 1) - s.charAt(k)));
    }
    return v;
  }

  /** Construct the sequence. */
  public A087594() {
    super(0, new A000040(), p -> {
      if (p.compareTo(Z.TEN) < 0) {
        return false;
      }
      Z q = p;
      while (true) {
        q = dd(q);
        if (!q.isProbablePrime()) {
          return false;
        }
        if (q.compareTo(Z.TEN) < 0) {
          return true;
        }
      }
    });
  }
}
