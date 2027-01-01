package irvine.oeis.a173;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A173087 Semiprimes k such that k^2 - 7 and k^2 + 7 are also semiprime.
 * @author Gregory Morse
 */
public class A173087 extends FilterSequence {

  /** Construct the sequence. */
  public A173087() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(n.square().subtract(7)) && Predicates.SEMIPRIME.is(n.square().add(7)));
  }
}
