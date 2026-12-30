package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightPreimages;

/**
 * A381610 Irregular table T(n, k), n &gt;= 0, k = 1..A381609(n), read by rows: the n-th row lists the numbers m such that A381607(m) = n.
 * @author Gregory Morse
 */
public class A381610 extends DigitWeightPreimages {

  /** Construct the sequence. */
  public A381610() {
    super(3, k -> Functions.FIBONACCI.l(2L * k + 2));
  }
}
