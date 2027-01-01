package irvine.oeis.a122;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A122964 Semiprimes with triangular indices.
 * @author Gregory Morse
 */
public class A122964 extends FilterSequence {

  /** Construct the sequence. */
  public A122964() {
    super(1, new A001358(), (k, n) -> Predicates.TRIANGULAR.is(k));
  }
}
