package irvine.oeis.a171;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A171890 Octonomial coefficient array.
 * @author Gregory Morse
 */
public class A171890 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A171890() {
    super(0, 0, n -> power(geometric(8), n));
  }
}
