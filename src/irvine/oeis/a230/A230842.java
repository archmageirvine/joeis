package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230842 Values of y such that x^2 + y^2 = 61^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230842 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230842() {
    super(61, true);
  }
}
