package irvine.oeis.a324;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324399 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j &gt;= 1, where f(n) = A000265(n) for all other numbers, except that f(n) = 0 if n is an odd prime, and f(1) = -1 and f(2) = -2.
 * @author Gregory Morse
 */
public class A324399 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324399() {
    super(1, new LambdaSequence(1, n -> n <= 2 ? Z.valueOf(-n) : Predicates.PRIME.is(n) ? Z.ZERO : Z.valueOf(n).makeOdd()));
  }
}
