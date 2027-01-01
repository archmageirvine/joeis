package irvine.oeis.a108;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a014.A014574;

/**
 * A108278 Numbers k such that k^2-1 and k^2+1 are semiprimes.
 * @author Gregory Morse
 */
public class A108278 extends FilterSequence {

  /** Construct the sequence. */
  public A108278() {
    super(1, new A014574(), k -> Predicates.SEMIPRIME.is(k.square().add(1)));
  }
}
