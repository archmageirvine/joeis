package irvine.oeis.a216;

import irvine.oeis.a214.A214374;

/**
 * A216681 G.f.: A(x) = 1 + x*A(x)^3 / ( A(I*x)*A(-I*x) ), where I^2 = -1.
 * @author Gregory Morse
 */
public class A216681 extends A214374 {

  /** Construct the sequence. */
  public A216681() {
    super(true);
  }
}
