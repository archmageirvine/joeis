package irvine.oeis.a209;

import irvine.oeis.a181.A181997;

/**
 * A209441 G.f. satisfies: x = Sum_{n&gt;=1} 1/A(x)^(5*n) * Product_{k=1..n} (1 - 1/A(x)^k).
 * @author Gregory Morse
 */
public class A209441 extends A181997 {

  /** Construct the sequence. */
  public A209441() {
    super(5, 1);
  }
}
