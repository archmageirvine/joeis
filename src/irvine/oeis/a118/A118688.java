package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A118688 Semiprimes for which the sum of the digits is also a semiprime.
 * @author Gregory Morse
 */
public class A118688 extends FilterSequence {

  /** Construct the sequence. */
  public A118688() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_SUM.l(n)));
  }
}
