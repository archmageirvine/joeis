package irvine.oeis.a214;

import irvine.oeis.a181.A181997;

/**
 * A214695 G.f. A(x) satisfies: x = Sum_{n&gt;=1} 1/A(x)^(10*n) * Product_{k=1..n} (1 - 1/A(x)^(2*k-1)).
 * @author Gregory Morse
 */
public class A214695 extends A181997 {

  /** Construct the sequence. */
  public A214695() {
    super(10, 2);
  }
}
