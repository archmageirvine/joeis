package irvine.oeis.a122;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A122492 Semiprimes k such that 1 + 2k + 3k^2 is also semiprime.
 * @author Gregory Morse
 */
public class A122492 extends FilterSequence {

  /** Construct the sequence. */
  public A122492() {
    super(1, new A001358(), k -> Predicates.SEMIPRIME.is(k.multiply(3).add(2).multiply(k).add(1)));
  }
}
