package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230962 Values of x such that x^2 + y^2 = 73^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230962 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230962() {
    super(73, false);
  }
}
