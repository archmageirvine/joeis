package irvine.oeis.a225;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A225223 Primes of the form p - 1, where p is a practical number (A005153).
 * @author Gregory Morse
 */
public class A225223 extends FilterSequence {

  /** Construct the sequence. */
  public A225223() {
    super(1, new A000040(), k -> Predicates.PRACTICAL.is(k.add(1)));
  }
}
