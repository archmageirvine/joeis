package irvine.oeis.a096;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A096179 Triangle read by rows: T(n,k) is the smallest positive integer having at least k of the first n positive integers as divisors.
 * @author Gregory Morse
 */
public class A096179 extends DivisorChainRows {

  /** Construct the sequence. */
  public A096179() {
    super(1, n -> divisibility(n, true));
  }
}
