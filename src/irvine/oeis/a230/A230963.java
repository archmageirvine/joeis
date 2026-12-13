package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230963 Values of y such that x^2 + y^2 = 73^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230963 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230963() {
    super(73, true);
  }
}
