package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A347933 Positive integers that can't be written in the form a+b+c for some positive integers a, b, and c satisfying gcd(a,b)=1, gcd(a,c)&gt;1, and gcd(b,c)&gt;1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A347933 extends FiniteSequence {

  /** Construct the sequence. */
  public A347933() {
    super(1, FINITE, new int[0]);
    // Let p < q be the first primes not dividing n. Take 0 < t < q with
    // pt = n mod q, then a = pt, c = pqk and b = n-a-c. Among k = 1..t
    // choose b/q = 1 modulo the part of t coprime to p. As p does not
    // divide b, gcd(a,b) = 1. This works whenever n > p(q^2-1).
    // If q >= 19, n >= q#/(pq) > q^3: q# > q^5 from 19 on by Bertrand.
    // Otherwise p <= 13, q <= 17.
    for (int n = 1; n <= 13 * (17 * 17 - 1); ++n) {
      if (!is(n)) {
        add(Z.valueOf(n));
      }
    }
  }

  private static boolean is(final int n) {
    for (int a = 2; 2 * a < n; ++a) {
      for (int b = a + 1; b < n - a; ++b) {
        final int c = n - a - b;
        if (Functions.GCD.i(a, c) > 1 && Functions.GCD.i(b, c) > 1 && Functions.GCD.i(a, b) == 1) {
          return true;
        }
      }
    }
    return false;
  }
}
