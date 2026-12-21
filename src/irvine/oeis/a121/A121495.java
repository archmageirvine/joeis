package irvine.oeis.a121;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A121495 Numbers k such that k and k+1 are composite and squarefree.
 * @author Gregory Morse
 */
public class A121495 extends FilterSequence {

  /** Construct the sequence. */
  public A121495() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.isProbablePrime()) && (!n
        .add(1).isProbablePrime()) && Predicates.SQUARE_FREE.is(n) && Predicates.SQUARE_FREE.is(n.add(1)));
  }
}
