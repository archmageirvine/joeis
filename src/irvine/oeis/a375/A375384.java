package irvine.oeis.a375;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A375384 Triangular numbers that are sandwiched between two squarefree semiprimes.
 * @author Gregory Morse
 */
public class A375384 extends FilterSequence {

  /** Construct the sequence. */
  public A375384() {
    super(1, new A000217(), n -> Predicates.SEMIPRIME.is(n.subtract(1)) && !n.subtract(1).isSquare()
      && Predicates.SEMIPRIME.is(n.add(1)) && !n.add(1).isSquare());
  }
}
