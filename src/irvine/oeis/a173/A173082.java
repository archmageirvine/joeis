package irvine.oeis.a173;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A173082 Semiprimes q such that q^2+2 and q^2-2 are also semiprimes.
 * @author Gregory Morse
 */
public class A173082 extends FilterSequence {

  /** Construct the sequence. */
  public A173082() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(n.square().subtract(2)) && Predicates.SEMIPRIME.is(n.square().add(2)));
  }
}
