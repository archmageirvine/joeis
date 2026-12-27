package irvine.oeis.a135;

import irvine.oeis.gf.GeometricExponentialProducts;

/**
 * A135077 E.g.f. A(x) = 1 + Sum_{n&gt;=1} (1/n!)*Product_{k=0..n-1} [exp(2^k*x) - 1].
 * @author Gregory Morse
 */
public class A135077 extends GeometricExponentialProducts {

  /** Construct the sequence. */
  public A135077() {
    super(2);
  }
}
