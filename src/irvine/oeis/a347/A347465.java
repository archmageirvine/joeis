package irvine.oeis.a347;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A347465 Numbers whose multiset of prime indices has alternating product &gt; 1.
 * @author Gregory Morse
 */
public class A347465 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A347465() {
    super(false, p -> alternateProduct(p, (p.length - 1) & 1) > alternateProduct(p, p.length & 1));
  }
}
