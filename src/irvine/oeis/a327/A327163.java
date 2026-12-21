package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.a034.A034448;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327163 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = gcd(n,usigma(n)) * (-1)^[gcd(n,usigma(n))==n], and usigma is the sum of unitary divisors of n (A034448).
 * @author Gregory Morse
 */
public class A327163 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A327163() {
    super(1, new SimpleTransformSequence(1, new A034448(), (n, t) -> {
      final Z g = t.gcd(Z.valueOf(n));
      return g.equals(Z.valueOf(n)) ? g.negate() : g;
    }));
  }
}
