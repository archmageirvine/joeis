package irvine.oeis.a115;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115228 Nonsquarefree numbers n such that 2n+1 is also nonsquarefree (A013929).
 * @author Gregory Morse
 */
public class A115228 extends FilterSequence {

  /** Construct the sequence. */
  public A115228() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!Predicates.SQUARE_FREE.is(n)) && (!Predicates.SQUARE_FREE.is(n.multiply(2).add(1))));
  }
}
