package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230744 Values of y such that x^2 + y^2 = 41^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230744 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230744() {
    super(41, true);
  }
}
