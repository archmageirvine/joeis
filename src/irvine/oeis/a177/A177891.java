package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A177891 Numbers n such that sum of proper (or aliquot) divisors of n is a semiprime.
 * @author Gregory Morse
 */
public class A177891 extends FilterSequence {

  /** Construct the sequence. */
  public A177891() {
    super(1, new A000027(), n -> Predicates.SEMIPRIME.is(Functions.SIGMA1.z(n).subtract(n)));
  }
}
