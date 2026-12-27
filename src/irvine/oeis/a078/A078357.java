package irvine.oeis.a078;

import irvine.oeis.a077.A077426;

/**
 * A078357 Minimal positive solution x of Pell equation y^2 - A077426(n)*x^2 = -4.
 * @author Gregory Morse
 */
public class A078357 extends A078361 {

  /** Construct the sequence. */
  public A078357() {
    super(new A077426(), false, t -> t[1]);
  }
}
