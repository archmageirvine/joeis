package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230841 Values of x such that x^2 + y^2 = 61^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230841 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230841() {
    super(61, false);
  }
}
