package irvine.oeis.a174;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A174653 Semiprimes s such that neither s-1 nor s+1 is semiprime.
 * @author Gregory Morse
 */
public class A174653 extends FilterSequence {

  /** Construct the sequence. */
  public A174653() {
    super(1, new A001358(), n -> !Predicates.SEMIPRIME.is(n.subtract(1)) && !Predicates.SEMIPRIME.is(n.add(1)));
  }
}
