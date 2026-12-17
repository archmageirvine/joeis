package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323374 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = A323373(n) for all other numbers, except f(p) = -(p mod 2) for primes p.
 * @author Gregory Morse
 */
public class A323374 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323374() {
    super(1, new SimpleTransformSequence(1, new A323373(), (n, v) -> Z.valueOf(n).isPrime() ? Z.valueOf(-(n % 2)) : v));
  }
}
