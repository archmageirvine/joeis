package irvine.oeis.a382;

import irvine.oeis.triangle.LogProductPowerArray;

/**
 * A382799 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] 1 / (1 - log(1-x) * log(1-y))^2.
 * @author Gregory Morse
 */
public class A382799 extends LogProductPowerArray {
  /** Construct the sequence. */
  public A382799() {
    super(0, 0, 2, false);
  }
}
