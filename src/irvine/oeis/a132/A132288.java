package irvine.oeis.a132;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A132288 Odd palindromes which are semiprimes with an even number of digits.
 * @author Gregory Morse
 */
public class A132288 extends FilterSequence {

  /** Construct the sequence. */
  public A132288() {
    super(1, new A132285(), n -> Predicates.SEMIPRIME.is(n));
  }
}
