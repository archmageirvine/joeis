package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.a122.A122111;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331174 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = min(n, A122111(n)), for all other n, except for odd primes p, f(p) = 0.
 * @author Gregory Morse
 */
public class A331174 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A331174() {
    super(1, new SimpleTransformSequence(1, new A122111(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v.min(Z.valueOf(n))));
  }
}
