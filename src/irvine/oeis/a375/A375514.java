package irvine.oeis.a375;

import irvine.math.predicate.Predicates;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A375514 Numbers k such that floor((k^3 - k)/4) is squarefree.
 * @author Gregory Morse
 */
public class A375514 extends FilterSequence {

  /** Construct the sequence. */
  public A375514() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Predicates.SQUARE_FREE.is(new Q(n.pow(3).subtract(n), 4).floor()));
  }
}
