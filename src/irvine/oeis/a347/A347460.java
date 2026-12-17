package irvine.oeis.a347;

import irvine.oeis.AlternatingFactorizations;

/**
 * A347460 Number of distinct possible alternating products of factorizations of n.
 * @author Gregory Morse
 */
public class A347460 extends AlternatingFactorizations {

  /** Construct the sequence. */
  public A347460() {
    super(Mode.DISTINCT, false);
  }
}
