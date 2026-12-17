package irvine.oeis.a347;

import irvine.oeis.AlternatingFactorizations;

/**
 * A347439 Number of factorizations of n with integer reciprocal alternating product.
 * @author Gregory Morse
 */
public class A347439 extends AlternatingFactorizations {

  /** Construct the sequence. */
  public A347439() {
    super(Mode.RECIPROCAL, false);
  }
}
