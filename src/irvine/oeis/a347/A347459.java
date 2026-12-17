package irvine.oeis.a347;

import irvine.oeis.AlternatingFactorizations;

/**
 * A347459 Number of factorizations of n^2 with integer reciprocal alternating product.
 * @author Gregory Morse
 */
public class A347459 extends AlternatingFactorizations {

  /** Construct the sequence. */
  public A347459() {
    super(Mode.RECIPROCAL, true);
  }
}
