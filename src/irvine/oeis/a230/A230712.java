package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230712 Values of x such that x^2 + y^2 = 37^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230712 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230712() {
    super(37, false);
  }
}
