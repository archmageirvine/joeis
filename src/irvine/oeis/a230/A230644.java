package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230644 Values of x such that x^2 + y^2 = 29^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230644 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230644() {
    super(29, false);
  }
}
