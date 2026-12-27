package irvine.oeis.a341;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A341674 Irregular triangle read by rows giving the strictly inferior divisors of n.
 * @author Gregory Morse
 */
public class A341674 extends DivisorChainRows {

  /** Construct the sequence. */
  public A341674() {
    super(1, n -> strictDivisors(n, false));
  }
}
