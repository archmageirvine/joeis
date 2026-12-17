package irvine.oeis.a347;

import irvine.oeis.AlternatingFactorizations;

/**
 * A347708 Number of distinct possible alternating products of odd-length factorizations of n.
 * @author Gregory Morse
 */
public class A347708 extends AlternatingFactorizations {

  /** Construct the sequence. */
  public A347708() {
    super(Mode.ODD_DISTINCT, false);
  }
}
