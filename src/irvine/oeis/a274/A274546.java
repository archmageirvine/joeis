package irvine.oeis.a274;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A274546 Numbers m such that 5*m is squarefree.
 * @author Gregory Morse
 */
public class A274546 extends FilterSequence {

  /** Construct the sequence. */
  public A274546() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> (!n.mod(Z.valueOf(5)).equals(Z.valueOf(0))) && Predicates.SQUARE_FREE.is(n));
  }
}
