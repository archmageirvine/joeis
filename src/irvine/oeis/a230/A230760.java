package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230760 Values of y such that x^2 + y^2 = 53^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230760 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230760() {
    super(53, true);
  }
}
