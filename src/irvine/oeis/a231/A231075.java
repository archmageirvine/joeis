package irvine.oeis.a231;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.util.string.English;

/**
 * A231075 Primes with a prime number of letters (A005589) in their (American) English name.
 * @author Gregory Morse
 */
public class A231075 extends FilterSequence {

  /** Construct the sequence. */
  public A231075() {
    super(1, new A000040(), k -> Predicates.PRIME.is(English.SINGLETON.toRawText(k.intValueExact()).length()));
  }
}
