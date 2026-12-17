package irvine.oeis.a347;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A347457 Heinz numbers of integer partitions with integer alternating product.
 * @author Gregory Morse
 */
public class A347457 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A347457() {
    super(true, p -> alternateProduct(p, 0) % alternateProduct(p, 1) == 0);
  }
}
