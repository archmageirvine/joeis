package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.a000.A000203;
import irvine.oeis.a009.A009195;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A326192 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; A009195(i) = A009195(j) and f(i) = f(j), where f(n) = gcd(n,sigma(n)) * (-1)^[gcd(n,sigma(n))==n] and A009195(n) = gcd(n, phi(n)).
 * @author Gregory Morse
 */
public class A326192 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A326192() {
    super(1, new A009195(), new SimpleTransformSequence(1, new A000203(), (n, t) -> {
      final Z g = t.gcd(Z.valueOf(n));
      return g.equals(Z.valueOf(n)) ? g.negate() : g;
    }));
  }
}
