package irvine.oeis.a259;

import irvine.oeis.base.DigitEdits;
import irvine.oeis.base.DigitSetRows;

/**
 * A259433 Irregular table read by rows: suppose n has d decimal digits; then T(n,j) for 1 &lt;= j &lt;= d is the number obtained by discarding the d-j least significant digits of n.
 * @author Gregory Morse
 */
public class A259433 extends DigitSetRows {

  /** Construct the sequence. */
  public A259433() {
    super(1, n -> DigitEdits.endRows(n + 1, true));
  }
}
