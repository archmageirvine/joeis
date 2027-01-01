package irvine.oeis.a111;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A111168 Semiprimes n such that 2*n - 1 is also a semiprime.
 * @author Gregory Morse
 */
public class A111168 extends FilterSequence {

  /** Construct the sequence. */
  public A111168() {
    super(1, new A001358(), k -> Predicates.SEMIPRIME.is(k.multiply2().subtract(1)));
  }
}
