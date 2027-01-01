package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A365849 Triangular numbers that are the product of two distinct prime numbers of the form 4*k + 3.
 * @author Gregory Morse
 */
public class A365849 extends FilterSequence {

  /** Construct the sequence. */
  public A365849() {
    super(1, new A000217(), n -> n.mod(4) == 1 && !n.isSquare() && Predicates.SEMIPRIME.is(n) && Functions.LPF.l(n) % 4 == 3);
  }
}
