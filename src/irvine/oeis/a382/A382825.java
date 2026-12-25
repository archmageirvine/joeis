package irvine.oeis.a382;

import irvine.oeis.triangle.LogProductPowerArray;

/**
 * A382825 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] 1 / ( (1-x) * (1-y) * (1 - log(1-x) * log(1-y))^3 ).
 * @author Gregory Morse
 */
public class A382825 extends LogProductPowerArray {
  /** Construct the sequence. */
  public A382825() {
    super(0, 0, 3, true);
  }
}
