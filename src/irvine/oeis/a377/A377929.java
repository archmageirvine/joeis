package irvine.oeis.a377;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.PracticalDivisorProducts;

/**
 * A377929 Quasi-practical numbers: positive integers m such that every k &lt;= sigma(m)-m is a sum of distinct proper divisors of m.
 * @author Gregory Morse
 */
public class A377929 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A377929() {
    super(1, 1, PracticalDivisorProducts::isQuasi);
  }
}
