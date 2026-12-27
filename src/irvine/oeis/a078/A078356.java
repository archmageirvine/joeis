package irvine.oeis.a078;

import irvine.oeis.a077.A077426;

/**
 * A078356 Minimal positive solution z of Pell equation z^2 - A077426(n)*t^2 = -4.
 * @author Gregory Morse
 */
public class A078356 extends A078361 {

  /** Construct the sequence. */
  public A078356() {
    super(new A077426(), false, t -> t[0]);
  }
}
