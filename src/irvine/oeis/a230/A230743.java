package irvine.oeis.a230;

import irvine.oeis.GaussianPrimePower;

/**
 * A230743 Values of x such that x^2 + y^2 = 41^n with x and y coprime and 0 &lt; x &lt; y.
 * @author Gregory Morse
 */
public class A230743 extends GaussianPrimePower {

  /** Construct the sequence. */
  public A230743() {
    super(41, false);
  }
}
