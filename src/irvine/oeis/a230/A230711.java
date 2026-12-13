package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230711 Values of y such that x^2 + y^2 = 5^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230711 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230711() {
    super(5, true);
  }
}
