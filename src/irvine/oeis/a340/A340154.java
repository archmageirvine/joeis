package irvine.oeis.a340;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A340154 Primes p such that p == 5 (mod 6) and p+1 is squarefree.
 * @author Gregory Morse
 */
public class A340154 extends FilterSequence {

  /** Construct the sequence. */
  public A340154() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.mod(Z.valueOf(6)).equals(Z.valueOf(5)) && n.isProbablePrime() && Predicates.SQUARE_FREE.is(n
        .add(1)));
  }
}
