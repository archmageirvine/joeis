package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a007.A007913;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322589 Lexicographically earliest such sequence a that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = 0 for odd primes, and f(n) = A007913(n) for any other number.
 * @author Gregory Morse
 */
public class A322589 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322589() {
    super(1, new SimpleTransformSequence(1, new A007913(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v));
  }
}
