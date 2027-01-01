package irvine.oeis.a111;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A111171 Semiprimes S such that 3*S - 1 is also a semiprime.
 * @author Gregory Morse
 */
public class A111171 extends FilterSequence {

  /** Construct the sequence. */
  public A111171() {
    super(1, new A001358(), k -> Predicates.SEMIPRIME.is(k.multiply(3).subtract(1)));
  }
}
