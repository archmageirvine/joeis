package irvine.oeis.a308;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A308464 Squarefree numbers of the form m^2 + 4.
 * @author Gregory Morse
 */
public class A308464 extends FilterSequence {

  /** Construct the sequence. */
  public A308464() {
    super(1, new LambdaSequence(1, k -> Z.valueOf(k).square().add(4)), Predicates.SQUARE_FREE::is);
  }
}
