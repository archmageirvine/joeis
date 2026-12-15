package irvine.oeis.a347;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A347454
 * @author Gregory Morse
 */
public class A347454 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A347454() {
    super(true, p -> alternateProduct(p, (p.length - 1) & 1) % alternateProduct(p, p.length & 1) == 0);
  }
}
