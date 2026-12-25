package irvine.oeis.a309;

import irvine.oeis.recur.PrimeProductNearDiagonal;

/**
 * A309802 a(n) is the coefficient of x^n in the polynomial Product_{i=1..n+2} (prime(i)*x-1).
 * @author Gregory Morse
 */
public class A309802 extends PrimeProductNearDiagonal {

  /** Construct the sequence. */
  public A309802() {
    super(2);
  }
}
