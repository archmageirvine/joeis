package irvine.oeis.a103;

import irvine.oeis.a102.A102086;

/**
 * A103237 Triangular matrix T, read by rows, that satisfies: T^3 + 3T^2 + 3T = SHIFTUP(T), also T^(n+2) + 3T^(n+1) + 3T^n = SHIFTUP(T^n - D*T^(n-1)) for all n, where D is a diagonal matrix with diagonal(D) = diagonal(T) = {1,2,3,...}.
 * @author Gregory Morse
 */
public class A103237 extends A102086 {

  /** Construct the sequence. */
  public A103237() {
    super(3, 3, 1);
  }
}
