package irvine.oeis.a249;

import irvine.oeis.a181.A181997;

/**
 * A249934 G.f. A(x) satisfies: x = Sum_{n&gt;=1} 1/A(x)^(3*n) * Product_{k=1..n} (1 - 1/A(x)^(2*k-1)).
 * @author Gregory Morse
 */
public class A249934 extends A181997 {

  /** Construct the sequence. */
  public A249934() {
    super(3, 2);
  }
}
