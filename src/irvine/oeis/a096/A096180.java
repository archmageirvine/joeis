package irvine.oeis.a096;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A096180 Triangle read by rows: fraction of integers having k of the first n positive integers as divisors is T(n,k)/A003418(n).
 * @author Gregory Morse
 */
public class A096180 extends DivisorChainRows {

  /** Construct the sequence. */
  public A096180() {
    super(1, n -> divisibility(n, false));
  }
}
