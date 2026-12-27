package irvine.oeis.a209;

import irvine.oeis.a181.A181997;

/**
 * A209442 G.f. satisfies: x = Sum_{n&gt;=1} 1/A(x)^(6*n) * Product_{k=1..n} (1 - 1/A(x)^k).
 * @author Gregory Morse
 */
public class A209442 extends A181997 {

  /** Construct the sequence. */
  public A209442() {
    super(6, 1);
  }
}
