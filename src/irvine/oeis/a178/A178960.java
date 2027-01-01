package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A178960 Numbers n such that n! contains every digit at least once.
 * @author Gregory Morse
 */
public class A178960 extends FilterSequence {

  /** Construct the sequence. */
  public A178960() {
    super(1, new A000027(), k -> Predicates.PANDIGITAL.is(Functions.FACTORIAL.z(k)));
  }
}
