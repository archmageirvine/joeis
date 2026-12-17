package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323161 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n&lt;=3) = -n, f(n) = 0 if n-1 is an odd prime, and f(n) = floor((n-1)/2) for all other numbers.
 * @author Gregory Morse
 */
public class A323161 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323161() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n <= 3 ? -n : n > 3 && Z.valueOf(n - 1).isPrime() ? 0 : (n - 1) / 2)));
  }
}
