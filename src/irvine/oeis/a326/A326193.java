package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.a000.A000203;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A326193 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = gcd(n,sigma(n)) * (-1)^[gcd(n,sigma(n))==n].
 * @author Gregory Morse
 */
public class A326193 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A326193() {
    super(1, new SimpleTransformSequence(1, new A000203(), (n, t) -> {
      final Z g = t.gcd(Z.valueOf(n));
      return g.equals(Z.valueOf(n)) ? g.negate() : g;
    }));
  }
}
