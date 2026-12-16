package irvine.oeis.a379;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A379722 Numbers whose prime indices do not have the same sum as product.
 * @author Gregory Morse
 */
public class A379722 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A379722() {
    super(true, p -> product(p) != sum(p));
  }
}
