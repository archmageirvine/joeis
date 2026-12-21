package irvine.oeis.a241;

import irvine.oeis.a122.A122111;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A241916 a(2^k) = 2^k, and for other numbers, if n = 2^e1 * 3^e2 * 5^e3 * ... p_k^e_k, then a(n) = 2^(e_k - 1) * 3^(e_{k-1}) * ... * p_{k-1}^e2 * p_k^(e1+1). Here p_k is the greatest prime factor of n (A006530), and e_k is its exponent (A071178), and the exponents e1, ..., e_{k-1} &gt;= 0.
 * @author Gregory Morse
 */
public class A241916 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A241916() {
    super(1, new A122111(), new A241909());
  }
}
