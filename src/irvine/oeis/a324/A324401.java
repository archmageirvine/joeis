package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324401 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j &gt;= 1, where f(n) = -1 if n is an odd prime, f(n) = -2 if n = 2^k, with k &gt; 1, and f(n) = n for all other numbers.
 * @author Gregory Morse
 */
public class A324401 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324401() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n > 2 && Z.valueOf(n).isPrime() ? -1 : n > 2 && Long.bitCount(n) == 1 ? -2 : n)));
  }
}
