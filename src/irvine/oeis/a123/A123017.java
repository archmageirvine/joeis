package irvine.oeis.a123;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A123017 Semiprimes k such that k+3 is also a semiprime.
 * @author Gregory Morse
 */
public class A123017 extends FilterSequence {

  /** Construct the sequence. */
  public A123017() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(n.add(3)));
  }
}
