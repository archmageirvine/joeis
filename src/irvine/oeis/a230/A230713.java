package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230713 Values of y such that x^2 + y^2 = 37^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230713 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230713() {
    super(37, true);
  }
}
