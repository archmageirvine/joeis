package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightPreimages;

/**
 * A368577 Irregular table T(n, k), n &gt;= 0, k = 1..A036497(n), read by rows; the n-th row lists the numbers m such that A331835(m) = n.
 * @author Gregory Morse
 */
public class A368577 extends DigitWeightPreimages {

  /** Construct the sequence. */
  public A368577() {
    super(2, k -> k == 0 ? 1 : Functions.PRIME.l(k));
  }
}
