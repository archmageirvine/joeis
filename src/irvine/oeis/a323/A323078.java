package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a097.A097246;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323078 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = 0 if n is an odd prime, and f(n) = A097246(n) for all other numbers.
 * @author Gregory Morse
 */
public class A323078 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323078() {
    super(1, new SimpleTransformSequence(1, new A097246(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v));
  }
}
