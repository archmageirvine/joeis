package irvine.oeis.a322;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a097.A097246;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322808 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = 0 if n is a squarefree number &gt; 2, and f(n) = A097246(n) for all other numbers.
 * @author Gregory Morse
 */
public class A322808 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322808() {
    super(1, new SimpleTransformSequence(1, new A097246(), (n, t) -> n > 2 && Predicates.SQUARE_FREE.is(n) ? Z.ZERO : t));
  }
}
