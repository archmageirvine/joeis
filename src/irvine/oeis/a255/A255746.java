package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A255746 Squarefree semiprimes n such that n+4 is also a squarefree semiprime.
 * @author Gregory Morse
 */
public class A255746 extends FilterSequence {

  /** Construct the sequence. */
  public A255746() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Predicates.SQUARE_FREE.is(n) && Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Predicates.SQUARE_FREE.is(n.add(4)) && Functions.BIG_OMEGA.z(n.add(4)).equals(Z.valueOf(2)));
  }
}
