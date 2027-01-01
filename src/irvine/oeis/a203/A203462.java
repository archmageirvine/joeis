package irvine.oeis.a203;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A203462 Numbers n such that n!! contains every digit at least once.
 * @author Gregory Morse
 */
public class A203462 extends FilterSequence {

  /** Construct the sequence. */
  public A203462() {
    super(1, new A000027(), k -> Predicates.PANDIGITAL.is(Functions.MULTIFACTORIAL.z(2, k)));
  }
}
