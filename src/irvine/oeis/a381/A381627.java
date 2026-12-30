package irvine.oeis.a381;

import irvine.oeis.base.DigitWeightPreimages;

/**
 * A381627 Irregular table T(n, k), n &gt;= 0, k = 1..A381625(n): the n-th row lists the numbers m such that A381624(m) = n.
 * @author Gregory Morse
 */
public class A381627 extends DigitWeightPreimages {

  /** Construct the sequence. */
  public A381627() {
    super(3, k -> (2L << k) - 1);
  }
}
