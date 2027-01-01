package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A366352 Lesser of 2 successive primes (k, k+4) sandwiching 3 consecutive nonsquarefree numbers.
 * @author Gregory Morse
 */
public class A366352 extends FilterSequence {

  /** Construct the sequence. */
  public A366352() {
    super(1, new A000040(), n -> Functions.NEXT_PRIME.z(n).equals(n.add(4)) && !Predicates.SQUARE_FREE.is(n.add(1)) && !Predicates.SQUARE_FREE.is(n.add(2)) && !Predicates.SQUARE_FREE.is(n.add(3)));
  }
}
