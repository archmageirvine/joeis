package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a291.A291756;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322587 Lexicographically earliest such sequence a that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = 0 for odd primes, and f(n) = A291756(n) [equally: A295887(n)] for any other number.
 * @author Gregory Morse
 */
public class A322587 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322587() {
    super(1, new SimpleTransformSequence(1, new A291756(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v));
  }
}
