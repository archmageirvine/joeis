package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324400 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j &gt;= 1, where f(n) = -1 if n = 2^k and k &gt; 0, and f(n) = n for all other numbers.
 * @author Gregory Morse
 */
public class A324400 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324400() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n > 1 && Long.bitCount(n) == 1 ? -1 : n)));
  }
}
