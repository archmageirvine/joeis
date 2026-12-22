package irvine.oeis.a146;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A146560 Squarefree semiprimes n such that n+1 is squarefree and n+2 is prime.
 * @author Gregory Morse
 */
public class A146560 extends FilterSequence {

  /** Construct the sequence. */
  public A146560() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Predicates.SQUARE_FREE.is(n) && Predicates.SQUARE_FREE.is(n.add(1)) && n.add(2).isProbablePrime());
  }
}
