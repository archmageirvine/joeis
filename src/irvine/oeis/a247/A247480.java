package irvine.oeis.a247;

import irvine.oeis.a181.A181997;

/**
 * A247480 G.f. A(x) satisfies: x = Sum_{n&gt;=1} 1/A(x)^(5*n) * Product_{k=1..n} (1 - 1/A(x)^(2*k-1)).
 * @author Gregory Morse
 */
public class A247480 extends A181997 {

  /** Construct the sequence. */
  public A247480() {
    super(5, 2);
  }
}
