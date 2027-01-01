package irvine.oeis.a103;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A103736 Fibonacci numbers with nonprime indices.
 * @author Gregory Morse
 */
public class A103736 extends FilterSequence {

  /** Construct the sequence. */
  public A103736() {
    super(0, new A000045(), (k, n) -> !Predicates.PRIME.is(k));
  }
}
