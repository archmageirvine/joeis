package irvine.oeis.a173;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A173083 Semiprimes q such that q^2+3 and q^2-3 are also semiprimes.
 * @author Gregory Morse
 */
public class A173083 extends FilterSequence {

  /** Construct the sequence. */
  public A173083() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(n.square().subtract(3)) && Predicates.SEMIPRIME.is(n.square().add(3)));
  }
}
