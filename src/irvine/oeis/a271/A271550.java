package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A271550 Numbers n such that n is a squarefree semiprime (i.e., omega(n) = 2 = Omega(n)) and phi(n) + 1 is a prime.
 * @author Gregory Morse
 */
public class A271550 extends FilterSequence {

  /** Construct the sequence. */
  public A271550() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Predicates.SQUARE_FREE.is(n) && Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Functions.PHI.z(n)
        .add(1).isProbablePrime());
  }
}
