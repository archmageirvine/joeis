package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a353.A353277;
import irvine.oeis.a364.A364255;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A374478 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A348717(i) = A348717(j) and A364255(i) = A364255(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A374478 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A374478() {
    // Removing trailing zeros normalizes the prime shift. The subsequent Doudna decoding is injective.
    super(1, new LambdaSequence(1, n -> n == 1 ? Z.ZERO : A353277.code(n).makeOdd()), new A364255().skip(1));
  }
}
