package irvine.oeis.a176;

import irvine.oeis.a174.A174599;

/**
 * A176198 Triangle, read by rows, T(n, k) = f(n,k,q) - f(n,0,q) + 1, where f(n, k, q) = [x^k](p(x,n,q)), p(x, n, q) = (1-x)^(n+1)*Sum_{k &gt;= 0} ( (q*k+1)^n + (q*(k+1)-1)^n )*x^k, and q = 2.
 * @author Gregory Morse
 */
public class A176198 extends A174599 {

  /** Construct the sequence. */
  public A176198() {
    super(2);
  }
}
