package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230622 Values of x such that x^2 + y^2 = 17^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230622 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230622() {
    super(17, false);
  }
}
