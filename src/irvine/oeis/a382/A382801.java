package irvine.oeis.a382;

import irvine.oeis.triangle.LogProductPowerArray;

/**
 * A382801 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] (1/2) * (1 / (1 - log(1-x) * log(1-y))^2 - 1).
 * @author Gregory Morse
 */
public class A382801 extends LogProductPowerArray {
  /** Construct the sequence. */
  public A382801() {
    super(1, 1, 2, false);
  }
}
