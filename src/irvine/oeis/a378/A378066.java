package irvine.oeis.a378;

import irvine.oeis.a377.A377666;

/**
 * A378066 Array read by ascending antidiagonals: A(n, k) = (-2*n)^k * Euler(k, (n - 1)/(2*n)) for n &gt;= 1 and A(0, k) = 1.
 * @author Gregory Morse
 */
public class A378066 extends A377666 {

  /** Construct the sequence. */
  public A378066() {
    super(true);
  }
}
