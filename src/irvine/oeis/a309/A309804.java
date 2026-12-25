package irvine.oeis.a309;

import irvine.oeis.recur.PrimeProductNearDiagonal;

/**
 * A309804 a(n) is the coefficient of x^n in the polynomial Product_{i=1..n+4} (prime(i)*x-1).
 * @author Gregory Morse
 */
public class A309804 extends PrimeProductNearDiagonal {

  /** Construct the sequence. */
  public A309804() {
    super(4);
  }
}
