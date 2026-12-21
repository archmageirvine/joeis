package irvine.oeis.a103;

import irvine.oeis.a102.A102086;

/**
 * A103236 Triangular matrix T, read by rows, that satisfies: T^2 + 2*T = SHIFTUP(T), also T^(n+1) + 2*T^n = SHIFTUP(T^n - D*T^(n-1)) for all n, where D is a diagonal matrix with diagonal(D) = diagonal(T) = {1,2,3,...}.
 * @author Gregory Morse
 */
public class A103236 extends A102086 {

  /** Construct the sequence. */
  public A103236() {
    super(2, 1);
  }
}
