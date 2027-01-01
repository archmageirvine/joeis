package irvine.oeis.a205;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A205581 Primes p whose smallest positive primitive root (mod p) is not squarefree.
 * @author Gregory Morse
 */
public class A205581 extends FilterSequence {

  /** Construct the sequence. */
  public A205581() {
    super(1, new A000040(), n -> !Predicates.SQUARE_FREE.is(Functions.LEAST_PRIMITIVE_ROOT.z(n)));
  }
}
