package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230623 Values of y such that x^2 + y^2 = 17^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230623 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230623() {
    super(17, true);
  }
}
