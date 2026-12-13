package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230759 Values of x such that x^2 + y^2 = 53^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230759 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230759() {
    super(53, false);
  }
}
