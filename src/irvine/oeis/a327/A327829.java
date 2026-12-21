package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A327829 Squarefree numbers with a prime number of prime factors.
 * @author Gregory Morse
 */
public class A327829 extends FilterSequence {

  /** Construct the sequence. */
  public A327829() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Predicates.SQUARE_FREE.is(n) && Functions.OMEGA.z(n).isProbablePrime());
  }
}
