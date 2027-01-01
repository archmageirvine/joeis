package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A116048 sigma(n) times the n-th prime gives a triangular number.
 * @author Gregory Morse
 */
public class A116048 extends FilterSequence {

  /** Construct the sequence. */
  public A116048() {
    super(1, new A000027(), k -> Predicates.TRIANGULAR.is(Functions.SIGMA1.z(k).multiply(Functions.PRIME.z(k))));
  }
}
