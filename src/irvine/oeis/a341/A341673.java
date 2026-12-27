package irvine.oeis.a341;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A341673 Irregular triangle read by rows giving the strictly superior divisors of n.
 * @author Gregory Morse
 */
public class A341673 extends DivisorChainRows {

  /** Construct the sequence. */
  public A341673() {
    super(1, n -> strictDivisors(n, true));
  }
}
