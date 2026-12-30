package irvine.oeis.a129;

import irvine.math.predicate.Predicates;
import irvine.oeis.a105.A105184;

/**
 * A129800 Prime numbers that can be written as the concatenation of two other prime numbers in exactly one way.
 * @author Gregory Morse
 */
public class A129800 extends A105184 {

  /** Construct the sequence. */
  public A129800() {
    // The published programs allow leading zeros in the suffix, e.g., 307 = 3 | 07.
    super((x, y) -> Predicates.PRIME.is(x) && Predicates.PRIME.is(y), true, true);
  }
}
