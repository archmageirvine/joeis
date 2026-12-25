package irvine.oeis.a309;

import irvine.oeis.recur.PrimeProductNearDiagonal;

/**
 * A309803 a(n) is the coefficient of x^n in the polynomial Product_{i=1..n+3} (prime(i)*x-1).
 * @author Gregory Morse
 */
public class A309803 extends PrimeProductNearDiagonal {

  /** Construct the sequence. */
  public A309803() {
    super(3);
  }
}
