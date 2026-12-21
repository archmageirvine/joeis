package irvine.oeis.a322;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A322810 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = 0 if n is an odd squarefree number &gt; 1, and f(n) = n for all other numbers.
 * @author Gregory Morse
 */
public class A322810 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322810() {
    super(1, new LambdaSequence(1, n -> n > 1 && (n & 1) == 1 && Predicates.SQUARE_FREE.is(n) ? Z.ZERO : Z.valueOf(n)));
  }
}
