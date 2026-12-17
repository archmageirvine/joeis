package irvine.oeis.a347;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A347455 Heinz numbers of integer partitions with non-integer alternating product.
 * @author Gregory Morse
 */
public class A347455 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A347455() {
    super(false, p -> alternateProduct(p, 0) % alternateProduct(p, 1) != 0);
  }
}
