package irvine.oeis.a109;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A109307 Numbers m such that m^2 + (m+/-1)^2 are both semiprimes.
 * @author Gregory Morse
 */
public class A109307 extends FilterSequence {

  /** Construct the sequence. */
  public A109307() {
    super(1, new A000027(), k -> Predicates.SEMIPRIME.is(k.square().add(k.subtract(1).square())) && Predicates.SEMIPRIME.is(k.square().add(k.add(1).square())));
  }
}
