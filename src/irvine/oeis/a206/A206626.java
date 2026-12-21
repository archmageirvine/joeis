package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A206626 Primes p such that p + previousprime(p) is a squarefree number.
 * @author Gregory Morse
 */
public class A206626 extends FilterSequence {

  /** Construct the sequence. */
  public A206626() {
    super(1, new A000040(), p -> !p.equals(Z.TWO) && Predicates.SQUARE_FREE.is(p.add(Functions.PREV_PRIME.z(p))));
  }
}
