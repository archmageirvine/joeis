package irvine.oeis.a332;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A332900 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = 0 if n &gt; 1 and n is a square or twice square, with f(n) = n for all other numbers.
 * @author Gregory Morse
 */
public class A332900 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A332900() {
    super(1, new LambdaSequence(1, n -> n > 1 && (Predicates.SQUARE.is(n) || ((n & 1) == 0 && Predicates.SQUARE.is(n / 2))) ? Z.ZERO : Z.valueOf(n)));
  }
}
