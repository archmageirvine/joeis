package irvine.oeis.a377;

import irvine.oeis.base.ZeckendorfQuotient;

/**
 * A377208 a(n) is the number of iterations that n requires to reach a noninteger or a Fibonacci number under the map x -&gt; x / z(x), where z(k) = A007895(k) is the number of terms in the Zeckendorf representation of k; a(n) = 0 if n is a Fibonacci number.
 * @author Gregory Morse
 */
public class A377208 extends ZeckendorfQuotient {

  /** Construct the sequence. */
  public A377208() {
    super(0);
  }
}
