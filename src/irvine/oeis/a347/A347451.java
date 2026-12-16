package irvine.oeis.a347;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A347451 Numbers whose multiset of prime indices has integer reciprocal alternating product.
 * @author Gregory Morse
 */
public class A347451 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A347451() {
    super(true, p -> alternateProduct(p, p.length & 1) % alternateProduct(p, (p.length - 1) & 1) == 0);
  }
}
