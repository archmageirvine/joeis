package irvine.oeis.a338;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003173;

/**
 * A338087 a(n) is the smallest prime number which can be represented as x^2 + h*y^2 with x &gt; 0 and y &gt; 0 for each h in the first n Heegner numbers (A003173).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338087 extends FiniteSequence {

  private static boolean represented(final long p, final long h) {
    if (h == 1) {
      return p == 2 || (p & 3) == 1;
    }
    for (long y = 1; h * y * y < p; ++y) {
      final long r = p - h * y * y;
      final long x = (long) Math.sqrt(r);
      if (x * x == r) {
        return true;
      }
    }
    return false;
  }

  protected A338087(final FiniteSequence forms) {
    super(1, FINITE, new int[0]);
    final Fast primes = new Fast();
    for (long p = 2; size() < forms.size(); p = primes.nextPrime(p)) {
      for (int k = 1; k <= forms.size() && represented(p, forms.a(k).longValueExact()); ++k) {
        if (k > size()) {
          add(Z.valueOf(p));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A338087() {
    this(new A003173());
  }
}
