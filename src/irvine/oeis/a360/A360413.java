package irvine.oeis.a360;

import irvine.oeis.base.DigitWeightPreimages;

/**
 * A360413 Irregular table T(n, k), n &gt;= 0, k = 1..A002487(n+1), read by rows; the n-th row lists the numbers k such that A065361(k) = n.
 * @author Gregory Morse
 */
public class A360413 extends DigitWeightPreimages {

  /** Construct the sequence. */
  public A360413() {
    super(3, k -> 1L << k);
  }
}
